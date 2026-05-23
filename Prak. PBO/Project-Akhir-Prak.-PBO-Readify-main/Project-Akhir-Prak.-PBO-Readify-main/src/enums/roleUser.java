/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enums;

/**
 *
 * @author HP
 */
public enum roleUser {
    ADMIN("admin"),
    USER("user");
    
    private final String value;
    
    roleUser(String value){
    this.value = value;
}
    
    public String getValue(){return value;}
    
    //konvensi dari String database ke enum
    public static roleUser fromString(String value){
        for (roleUser role : roleUser.values()){
            if(role.value.equalsIgnoreCase(value)){
                return role;
            }
        }
        throw new IllegalArgumentException("role tidak dikenali : " + value);
    }
    
    @Override
    public String toString(){
        return value;
    }
}
