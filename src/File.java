public class File {

    // variables:
    private String fileName;
    private String fileType;

    // constructor:
    public File(String fileName, String fileType) {
        setFileName(fileName);
        setFileType(fileType);
    }

    // getters & setters
    public String getFileName(){
        return fileName;
    }
    public void setFileName(String fileName){
        if (fileName == null || fileName.trim().isEmpty()){
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        this.fileName = fileName;
    }
    public String getFileType(){
        return fileType;
    }
    public void setFileType(String fileType){
        if (fileType == null || fileType.trim().isEmpty()){
            throw new IllegalArgumentException("File type cannot be null or empty");
        }
        this.fileType = fileType;
    }

    // methods:
    @Override public String toString(){
        return "File{" + "fileName='" + fileName + '\'' + ", fileType='" + fileType + '\'' + '}';
    }
    @Override public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof File)) return false;
        File other = (File) o;
        return fileName.equals(other.fileName) && fileType.equals(other.fileType);
    }
    @Override public int hashCode(){
        return fileName.hashCode() * 31 + fileType.hashCode();
    }
}
