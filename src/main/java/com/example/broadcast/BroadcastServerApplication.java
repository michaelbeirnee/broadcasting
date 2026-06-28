// class sits inside the com.example.boradcast packages
package.com.example.boradcast; 

//import commandline class - which runs CLI application
import picocli.CommandLine; 

//import command annotation used to defgine CLI commands
import picocli.CommandLine.Command; 

//this class as a picocli command 
@Command(
    //sets the name users enter for the root command
    name = "boradcast-server", 
    //describes what the root command does 
    description = "Start a boradcast server or connect as client"
    //automaticallly adds the --help and --version option 
    mixinStandardHelpOption = true; 

    //list our sub commands that belong under the root command
    subcommand = {
        //reister the command that starts the server
        StartCommand.class, 

        //register the command that connects a client
        ConnectCommand.class
    }
)

//declares the root application class and allows it to run as a command
public class BroadcastServerApplication{

    public static void main(String[] args){
        //sotres the CLI applicaiton exits code
        int exitCode = new CommandLine(
            new BoradcastServerApplication()
        ).execute(args); 

        //end the program using the returned exit code
        System.exit(exitCode); 
    }

    //overides runnable run method 
    //object relational mapping
    @Override 
    //runs when no subcommand is provied 
    public void run(){
        System.out.println(
            "use either the start or connect command"
        ); 

        System.out.println(
            "run broadcast-server --help for instrcutions"
        ); 
    }
}