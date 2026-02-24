// write this code keeping in mind that there should not be any congitive complexity user is an object

    /*
	StringBuilder name= new Stringbuilder();
        if(user!=null) {
        name.append(user.getFName);
        If(user.getMName!=null){
            name.append(user.getMName);
        }
        name.append(user.getLName);
    }
	
	*/


public String buildFullName(User user) {
    if (user == null) {
        return "";
    }

    return Stream.of(
            user.getFName(),
            user.getMName(),
            user.getLName()
    )
    .filter(Objects::nonNull)
    .collect(Collectors.joining(" "));
}


/*
public class User {

    private String fName;
    private String mName;
    private String lName;

    public String getFullName() {
        return Stream.of(fName, mName, lName)
                .filter(Objects::nonNull)
                .collect(Collectors.joining(" "));
    }
}


*/
