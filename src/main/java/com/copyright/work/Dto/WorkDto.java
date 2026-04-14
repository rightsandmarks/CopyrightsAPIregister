package com.copyright.work.Dto;



import com.copyright.work.entity.DurationEnum;
import lombok.Data;

@Data
public class WorkDto {
    private String copyrightOwner; // : "Kumar",
    private String titleOfWork; //"Landscape Asset System"
    private String additionalInformation; // "Includes plant asset mapping, maintenance scheduling and GIS dashboard integration."

    public String getDurationYears() {
        return durationYears;
    }

    public void setDurationYears(String durationYears) {
        this.durationYears = durationYears;
    }

    public void setAdditionalInformation(String additionalInformation) {
        this.additionalInformation = additionalInformation;
    }

    public void setTitleOfWork(String titleOfWork) {
        this.titleOfWork = titleOfWork;
    }

    public void setCopyrightOwner(String copyrightOwner) {
        this.copyrightOwner = copyrightOwner;
    }

    private String durationYears; //10

    // Explicit getters (optional, Lombok already generates these)
    public String getCopyrightOwner() {
        return copyrightOwner;
    }

    public String getTitleOfWork() {
        return titleOfWork;
    }

    public String getAdditionalInformation() {
        return additionalInformation;
    }


}
