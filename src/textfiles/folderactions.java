package textfiles;

import java.io.File;

public class folderactions {
	public static void createFolder(String folderpath){
        File folder=new File(folderpath);
        if(!folder.exists()){
        	folder.mkdir();
			System.out.println("Folder created successfully"+ folderpath);
        }	
    }
	
//	check folder is exists or not
	public static boolean folderexists(String folderpath){
		File folder=new File(folderpath);
		return folder.exists();
	}
	
//	rename a folder
	public static void renameFolder(String oldfolderpath,String newfolderpath){
		File olderfolder=new File(oldfolderpath);
		File newfolder=new File(newfolderpath);
		if(olderfolder.exists()){
			olderfolder.renameTo(newfolder);
			System.out.println("Folder renamed successfully");
		}
		else{
			System.out.println("Folder does not exists");
		}
	}  
	
//	delete a folder
	public static void deleteFolder(String folderpath){
		File folder=new File(folderpath);
		if(folder.exists()){
			for(File file:folder.listFiles()){
				file.delete();
			}
			folder.delete();
			System.out.println("Folder deleted successfully");
		}
		else{
			System.out.println("Folder does not exists");
		} 
	}
	

    public static void main(String[] args) {
        String folderpath="C:\\Users\\navee\\student_photos";
        createFolder(folderpath);
        boolean foldersexists=folderexists(folderpath);
        System.out.println("Folder exists: " + foldersexists);
        renameFolder(folderpath,"C:\\Users\\navee\\student_photos_renamed");
        deleteFolder("C:\\Users\\navee\\student_photos_renamed");
    }
}
