package com.gxu.innovation_danger_rock_mseism.data.request;

public class UploadFormRequest extends BaseRequest{

    private String filename;
    private String fileOriginalName;
    private String filepath;
    private String fileShortName;
    private String fileDescription;
    private String token;

    @Override
    public String getToken() {
        return token;
    }

    @Override
    public void setToken(String token) {
        this.token = token;
    }



    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFileOriginalName() {
        return fileOriginalName;
    }

    public void setFileOriginalName(String fileOriginalName) {
        this.fileOriginalName = fileOriginalName;
    }

    public String getFilepath() {
        return filepath;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }

    public String getFileShortName() {
        return fileShortName;
    }

    public void setFileShortName(String fileShortName) {
        this.fileShortName = fileShortName;
    }

    public String getFileDescription() {
        return fileDescription;
    }

    public void setFileDescription(String fileDescription) {
        this.fileDescription = fileDescription;
    }

    @Override
    public String toString() {
        return "UploadFormRequest{" +
                "filename='" + filename + '\'' +
                ", fileOriginalName='" + fileOriginalName + '\'' +
                ", filepath='" + filepath + '\'' +
                ", fileShortName='" + fileShortName + '\'' +
                ", fileDescription='" + fileDescription + '\'' +
                '}';
    }
}
