package com.eslhub;

public class ConsoleLabelSender implements LabelSender{
        @Override
        public void send(String labelId, String screenText){
            System.out.println("[" + labelId + "] ┌──────────────┐");
            System.out.println("[" + labelId + "]   " + screenText);
            System.out.println("[" + labelId + "] └──────────────┘");
        }
}

