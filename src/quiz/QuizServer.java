package quiz;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

/**
 *  smart QUIZ server class
 *  server that quizes a client
 */

public class QuizServer {

	// declaring variables

		ServerSocket Ssocket =null;
		Socket s = null;

		BufferedReader is =null; // to read client commands
		PrintWriter pw =null; // to write response to Client

		Random rand = new Random();  // to generate random number

		/**
		 * function to establish connection between Client and server
		 */
		public void connection() {

			try {
				// listen for Clients on port 7777
				Ssocket = new ServerSocket(7777);
				System.out.println("LISTENING on localhost port:" +7777);
				s = Ssocket.accept();
				// instantiate input and output Streams
				pw =new PrintWriter(s.getOutputStream(),true);
				is = new BufferedReader(new InputStreamReader(s.getInputStream()));
				pw.println("HOWZIT");
				pw.flush();
				String response = null;
			 while(response != "SUPER") {
				//responding upon connection

					response= is.readLine().trim();
				// check if client responds with SUPER to continue convo
				if(response.equals("SUPER")) {
					pw.println("ANSWER the Question:How do you say Happy Birthday in South Africa? or CHEERS(NB:ANSWER NEEDS TO BE IN THIS FORMAT :ANS (Answer))");
					pw.flush();
					break;
				}else {

					pw.println("INVALID INPUT : PLEASE RESPOND WITH [SUPER] IF YOU WISH TO START A QUIZ SESSION" );
					pw.flush();
				}
			 }
				// count the number of responses
				for (int icount=1;icount<5;icount++)
				{
					// local variable num for randomly generated number
					int num =	randg(3,1);
					 String ans =is.readLine().trim();
					if (ans.equals("CHEERS")) {

						pw.println("#0"+icount +" Ok Bye");
						pw.flush();
						pw.close();
					}

					else if ( ans.startsWith("ANS")&& ans.contains("Gelukkige")|| ans.contains("verjaarsdag"))
					{
						pw.println("#0"+ icount +" [Baie dankie]");
					}
					else if (ans.startsWith("ANS Happy")) {

						if(num==1)
						{
							pw.println("#0"+ icount +" Thanks");
						}
						else if(num==2)
						{
                          pw.println("#0"+ icount +" Hooray");
						}
						else if(num==3)
						{
							pw.println("#0"+ icount +" To You");
						}
					}
					else {

						if (num==1) {

							pw.println("#0"+ icount +" Escusez-moi?");
						}
						if(num==2) {
							pw.println("#0"+ icount +" Oh ok");
						}
						if (num==3) {
							pw.println("#0"+ icount +" Nein");
						}
					};
				}
				pw.flush();
				pw.println("HAMBA KAHLE-you Had 4 Chances");
				pw.flush();
			}
			catch(IOException e) {

				System.out.println("Not LISTENING on Port 7777 ");
			}finally {

				try {

					if(s !=null) {
						pw.close();
						s.close();
					}

				}catch(IOException e)
				{
					System.out.println("Could Not close Connection ");
				}

			}

		};

		/**
		 * generates random number
		 * @param max number
		 * @param min number
		 * @return randn , the generated number
		 */
		public int randg(int max,int min) {

			int randn= rand.nextInt(max)+min;
			return randn;
		}

        /**
         * parameterless constructor
         */
		public void start() {

			connection();

		}
}
