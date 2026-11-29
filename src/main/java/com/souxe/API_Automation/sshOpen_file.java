package com.souxe.API_Automation;
import com.jcraft.jsch.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;


public class sshOpen_file {

	    private static final String REMOTE_HOST = "172.25.100.37";
	    private static final String USERNAME = "odin";
	    private static final String PASSWORD = "odin"; // Or use private key
	    private static final int REMOTE_PORT = 22; // Standard SSH port

	    public static void main(String[] args) {
	        JSch jsch = new JSch();
	        Session session = null;
	        ChannelExec channel = null;

	        try {
	            // For private key authentication (recommended for production):
	            // jsch.addIdentity("/path/to/your/private_key"); 

	            session = jsch.getSession(USERNAME, REMOTE_HOST, REMOTE_PORT);

	            // For password authentication:
	            session.setPassword(PASSWORD);

	            // Set this with caution for production environments. 
	            // Better to manage known_hosts file.
	            session.setConfig("StrictHostKeyChecking", "no"); 

	            System.out.println("Connecting to remote Linux server via SSH...");
	            session.connect();
	            System.out.println("Connected.");

	            // The command to execute the .sh file on the remote Linux server
	            // Ensure the script has execute permissions (chmod +x script.sh)
	            // And provide the full path to the script if not in the user's home directory.
	            String command = "bash /path/to/your/remote_script.sh arg1 arg2"; 

	            channel = (ChannelExec) session.openChannel("exec");
	            channel.setCommand(command);

	            // Get input and error streams
	            BufferedReader in = new BufferedReader(new InputStreamReader(channel.getInputStream()));
	            BufferedReader err = new BufferedReader(new InputStreamReader(channel.getErrStream()));

	            channel.connect();

	            String line;
	            System.out.println("\nRemote Script Output:");
	            while ((line = in.readLine()) != null) {
	                System.out.println(line);
	            }

	            System.out.println("\nRemote Script Error Output:");
	            while ((line = err.readLine()) != null) {
	                System.err.println(line);
	            }

	            int exitStatus = channel.getExitStatus();
	            System.out.println("\nRemote Script exited with code: " + exitStatus);

	            if (exitStatus != 0) {
	                System.err.println("Remote script execution failed!");
	            }

	        } catch (JSchException e) {
	            System.err.println("JSch Error: " + e.getMessage());
	            e.printStackTrace();
	        } catch (IOException e) {
	            System.err.println("IO Error: " + e.getMessage());
	            e.printStackTrace();
	        } finally {
	            if (channel != null) {
	                channel.disconnect();
	            }
	            if (session != null) {
	                session.disconnect();
	            }
	            System.out.println("Disconnected from remote Linux server.");
	        }
	    }
	
	
  }
