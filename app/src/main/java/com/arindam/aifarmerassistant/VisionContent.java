package com.arindam.aifarmerassistant;

import java.util.List;

public class VisionContent {

    private List<VisionPart> parts;

    public VisionContent(List<VisionPart> parts) {
        this.parts = parts;
    }

    public List<VisionPart> getParts() {
        return parts;
    }

    public void setParts(List<VisionPart> parts) {
        this.parts = parts;
    }
}