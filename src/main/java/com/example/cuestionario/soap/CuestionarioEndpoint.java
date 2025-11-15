package com.example.cuestionario.soap;

import com.example.cuestionario.*;
import com.example.cuestionario.model.Answer;
import com.example.cuestionario.model.Question;
import com.example.cuestionario.model.Survey;
import com.example.cuestionario.model.User;
import com.example.cuestionario.repository.AnswerRepository;
import com.example.cuestionario.repository.QuestionRepository;
import com.example.cuestionario.repository.SurveyRepository;
import com.example.cuestionario.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.time.format.DateTimeFormatter;

@Endpoint
public class CuestionarioEndpoint {
    private static final String NAMESPACE_URI = "http://www.example.com/cuestionario";

    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private AnswerRepository answerRepository;
    @Autowired
    private SurveyRepository surveyRepository;
    @Autowired
    private UserRepository userRepository;

    // --- Question Operations ---

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getQuestionByIdRequest")
    @ResponsePayload
    public GetQuestionByIdResponse getQuestionById(@RequestPayload GetQuestionByIdRequest request) {
        GetQuestionByIdResponse response = new GetQuestionByIdResponse();
        Question question = questionRepository.findById(request.getIdPregunta())
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + request.getIdPregunta()));
        
        QuestionType questionType = new QuestionType();
        questionType.setIdPregunta(question.getIdPregunta());
        questionType.setTextPregunta(question.getTextPregunta());
        questionType.setIdEncuesta(question.getSurvey().getIdEncuesta());

        response.setQuestion(questionType);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addQuestionRequest")
    @ResponsePayload
    public AddQuestionResponse addQuestion(@RequestPayload AddQuestionRequest request) {
        AddQuestionResponse response = new AddQuestionResponse();
        ServiceStatus serviceStatus = new ServiceStatus();

        Survey survey = surveyRepository.findById(request.getIdEncuesta())
                .orElseThrow(() -> new RuntimeException("Survey not found with id: " + request.getIdEncuesta()));

        Question question = new Question();
        question.setTextPregunta(request.getTextPregunta());
        question.setSurvey(survey);

        Question newQuestion = questionRepository.save(question);

        QuestionType questionType = new QuestionType();
        questionType.setIdPregunta(newQuestion.getIdPregunta());
        questionType.setTextPregunta(newQuestion.getTextPregunta());
        questionType.setIdEncuesta(newQuestion.getSurvey().getIdEncuesta());

        serviceStatus.setStatusCode("SUCCESS");
        serviceStatus.setMessage("Question added successfully.");
        response.setServiceStatus(serviceStatus);
        response.setQuestion(questionType);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateQuestionRequest")
    @ResponsePayload
    public UpdateQuestionResponse updateQuestion(@RequestPayload UpdateQuestionRequest request) {
        UpdateQuestionResponse response = new UpdateQuestionResponse();
        ServiceStatus serviceStatus = new ServiceStatus();

        Question question = questionRepository.findById(request.getIdPregunta())
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + request.getIdPregunta()));

        question.setTextPregunta(request.getTextPregunta());
        questionRepository.save(question);

        serviceStatus.setStatusCode("SUCCESS");
        serviceStatus.setMessage("Question updated successfully.");
        response.setServiceStatus(serviceStatus);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteQuestionRequest")
    @ResponsePayload
    public DeleteQuestionResponse deleteQuestion(@RequestPayload DeleteQuestionRequest request) {
        DeleteQuestionResponse response = new DeleteQuestionResponse();
        ServiceStatus serviceStatus = new ServiceStatus();

        questionRepository.deleteById(request.getIdPregunta());

        serviceStatus.setStatusCode("SUCCESS");
        serviceStatus.setMessage("Question deleted successfully.");
        response.setServiceStatus(serviceStatus);

        return response;
    }


    // --- Answer Operations ---

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAnswerByIdRequest")
    @ResponsePayload
    public GetAnswerByIdResponse getAnswerById(@RequestPayload GetAnswerByIdRequest request) {
        GetAnswerByIdResponse response = new GetAnswerByIdResponse();
        Answer answer = answerRepository.findById(request.getIdRespuesta())
                .orElseThrow(() -> new RuntimeException("Answer not found with id: " + request.getIdRespuesta()));
        
        AnswerType answerType = new AnswerType();
        answerType.setIdRespuesta(answer.getIdRespuesta());
        answerType.setTextoRespuesta(answer.getTextoRespuesta());
        answerType.setFechaRegistrada(answer.getFechaRegistrada().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        answerType.setIdPregunta(answer.getQuestion().getIdPregunta());
        answerType.setIdUsuario(answer.getUser().getIdUsuario());

        response.setAnswer(answerType);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addAnswerRequest")
    @ResponsePayload
    public AddAnswerResponse addAnswer(@RequestPayload AddAnswerRequest request) {
        AddAnswerResponse response = new AddAnswerResponse();
        ServiceStatus serviceStatus = new ServiceStatus();

        Question question = questionRepository.findById(request.getIdPregunta())
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + request.getIdPregunta()));
        User user = userRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getIdUsuario()));

        Answer answer = new Answer();
        answer.setTextoRespuesta(request.getTextoRespuesta());
        answer.setQuestion(question);
        answer.setUser(user);

        Answer newAnswer = answerRepository.save(answer);

        AnswerType answerType = new AnswerType();
        answerType.setIdRespuesta(newAnswer.getIdRespuesta());
        answerType.setTextoRespuesta(newAnswer.getTextoRespuesta());
        answerType.setFechaRegistrada(newAnswer.getFechaRegistrada().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        answerType.setIdPregunta(newAnswer.getQuestion().getIdPregunta());
        answerType.setIdUsuario(newAnswer.getUser().getIdUsuario());

        serviceStatus.setStatusCode("SUCCESS");
        serviceStatus.setMessage("Answer added successfully.");
        response.setServiceStatus(serviceStatus);
        response.setAnswer(answerType);

        return response;
    }
}
