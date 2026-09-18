package com.kavya.Audio_To_Text.service;

import com.openai.models.audio.AudioResponseFormat;
import org.springframework.ai.audio.transcription.AudioTranscriptionOptions;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.audio.transcription.AudioTranscriptionResponse;
import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionOptions;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    //docs link: https://docs.spring.io/spring-ai/reference/api/audio/transcriptions.html

    private final TranscriptionModel transcriptionModel;

    public ChatService(TranscriptionModel transcriptionModel) {
        this.transcriptionModel = transcriptionModel;
    }


    public String transcript(Resource audioFile){
        return transcriptionModel.transcribe(audioFile);
    }

    public String transcriptWithOptions(Resource audioFile){

        //Docs link: https://docs.spring.io/spring-ai/reference/api/audio/transcriptions/openai-transcriptions.html

        OpenAiAudioTranscriptionOptions transcriptionOptions = OpenAiAudioTranscriptionOptions.builder()
                .language("en")
                .temperature(0f)
                .build();
        AudioTranscriptionPrompt prompt = new AudioTranscriptionPrompt(audioFile, transcriptionOptions);
        AudioTranscriptionResponse response = transcriptionModel.call(prompt);
        return response.getResult().getOutput();
    }

}
