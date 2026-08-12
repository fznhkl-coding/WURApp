
/**
 * Write a description of class WURApp_LinkedList here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
import java.io.*;
public class WURApp_Stack
{
    public static void main (String args[])
    {
        //Scanner declaration
        Scanner TextInput=new Scanner(System.in);
        Scanner CharInput=new Scanner(System.in);
        Scanner NumInput=new Scanner(System.in);
        
        //Linkedlist/Stack Implementation
        Stack<WURecord> wurStack=new Stack<WURecord>();
        Stack<WURecord> tempStack=new Stack<WURecord>();
        Stack<WURecord> wurBinStack=new Stack<WURecord>();
        
        //Object Data Containers
        String recordID;
        String activityType;
        int durationMin;
        int countAct;
        String date;
        WURecord wurData;
        
        //Input File data extraction (coming soon)
        try
        {
            FileReader fr= new FileReader("InputFile.txt");
            BufferedReader br= new BufferedReader(fr);
            
            StringTokenizer st=null;
            String dataRow=br.readLine();
            while(dataRow!=null)
            {
                st=new StringTokenizer(dataRow,";");
                recordID=st.nextToken();
                activityType=st.nextToken();
                durationMin=Integer.parseInt(st.nextToken());
                countAct=Integer.parseInt(st.nextToken());
                date=st.nextToken();
                
                wurData = new WURecord(recordID, activityType, durationMin, countAct, date);
                wurStack.push(wurData);
                
                dataRow=br.readLine();
            }
            
            br.close();
        }
        catch(Exception e) {System.err.println(e.getMessage());}
        
        //App Loop
        int menuOption=-1;
        while(menuOption!=0)
        {
            //Main Menu
            System.out.println("=======================");
            System.out.println("Water Usage Record App");
            System.out.println("=======================");
            
            //Options
            System.out.println("\nMain Menu\n----------\n[1] Add New Usage Record\n[2] Search Records by date\n[3] Remove Records by Date\n[4] Update Records Duration/Count\n[5] Display Records that Exceeds Limit\n[6] Undo Last Removal\n[0] Exit");
            
            System.out.print("\nSelect between option [1] - [6], [0] to exit: ");
            menuOption= NumInput.nextInt();
            NumInput.nextLine();
            
            //Invalid input check
            while(menuOption>6 || menuOption<0)
            {
                System.out.println("Invalid input, please try again.");
                System.out.print("Select between option from [1] - [6], [0] to exit: ");
                menuOption= NumInput.nextInt();
            }
            
            if(menuOption==1) //Add New Records
            {
                System.out.println("\n---------------------\nAdd New Usage Record\n---------------------");
                
                System.out.print("\nEnter Record ID: ");
                recordID=TextInput.nextLine();
                System.out.print("Enter Date (dd-mm-yyyy): ");
                date=TextInput.nextLine();
                System.out.print("Enter Activity Type (Shower/Dishwash): ");
                activityType=TextInput.nextLine();
                System.out.print("Enter Duration (Minute): ");
                durationMin=NumInput.nextInt();
                System.out.print("Enter Activity Count: ");
                countAct=NumInput.nextInt();
                NumInput.nextLine();
                
                wurData = new WURecord(recordID, activityType, durationMin, countAct, date);
                wurStack.push(wurData);
                
                System.out.println("\nRecord Added Successfully!");
                System.out.println("\n"+wurData.displayTip());
            }
            else if(menuOption==2) //SearchRecord(by Date)
            {
                System.out.println("\n--------------------\nSearch Usage Record\n--------------------");
                //Search Query
                System.out.print("\nEnter the date to be search (dd-mm-yyyy): ");
                String search=TextInput.nextLine();
                boolean found = false;
                
                //Search for Records
                if(wurStack.isEmpty())
                {
                    System.out.println("\nNo record found");
                    System.out.println("");
                }
                while(!wurStack.isEmpty())
                {
                    wurData = wurStack.pop();
                    if(wurData.getDate().equalsIgnoreCase(search))
                    {
                        found=true;
                        System.out.println("");
                        wurData.printer(); //Display Record
                    }
                    tempStack.push(wurData);
                }
                while(!tempStack.isEmpty()) //restore order to the original stack
                {
                    wurStack.push(tempStack.pop());
                }
                if(!found)
                {
                    System.out.println("No record found for date "+search);
                    continue;
                }
                System.out.println("");
            }
            else if(menuOption==3) //RemoveRecord(by Date)
            {
                System.out.println("\n--------------------\nRemove Usage Record\n--------------------");
                //Search Query
                System.out.print("\nEnter the date to be search (dd-mm-yyyy): ");
                String search=TextInput.nextLine();
                boolean found = false;
                
                //Search for Records
                if(wurStack.isEmpty())
                {
                    System.out.println("\nNo record found");
                    System.out.println("");
                }
                while(!wurStack.isEmpty())
                {
                    wurData = wurStack.pop();
                    if(wurData.getDate().equalsIgnoreCase(search))
                    {
                        found=true;
                        System.out.println("");
                        wurData.printer(); //Display Record
                    }
                    tempStack.push(wurData);
                }
                while(!tempStack.isEmpty()) //restore order to the original stack
                {
                    wurStack.push(tempStack.pop());
                }
                if(!found)
                {
                    System.out.println("No record found for date "+search);
                    continue;
                }
                System.out.println("");
                    
                //Record Query
                System.out.print("Enter Record ID for record that you wish to delete: ");
                String delete=TextInput.nextLine();
                //Finding record to be deleted
                found=false;
                    
                while(!wurStack.isEmpty())
                {
                    wurData = wurStack.pop();
                    if(wurData.getRecordID().equalsIgnoreCase(delete))
                    {
                        found=true;
                        System.out.print("Are you sure to delete this record?(y/n): ");
                        char confirm=CharInput.next().charAt(0);
                        CharInput.nextLine();
                        if(confirm=='Y' || confirm=='y')
                        {
                            wurBinStack.push(wurData); //move data to wurBinStack
                                
                            System.out.println("\nRecord deleted succesfully!");
                        }
                        else
                        {
                            tempStack.push(wurData);
                            System.out.println("Record deletion has been canceled.");
                        }
                        break;
                    }
                    else
                    {
                        tempStack.push(wurData);
                    }
                }
                //restoring data to wurStack
                while(!tempStack.isEmpty())
                {
                    wurStack.push(tempStack.pop());
                }
                if(!found)
                {
                    System.out.println("No record found for ID "+delete);
                }
            }
            else if(menuOption==4) //Update Records Duration/Count
            {
                System.out.println("\n--------------------\nUpdate Usage Record\n--------------------");
                //Search Query
                System.out.print("\nEnter the date to be search (dd-mm-yyyy): ");
                String search=TextInput.nextLine();
                boolean found = false;
                
                //Search for Records
                if(wurStack.isEmpty())
                {
                    System.out.println("\nNo record found");
                    System.out.println("");
                }
                while(!wurStack.isEmpty())
                {
                    wurData = wurStack.pop();
                    if(wurData.getDate().equalsIgnoreCase(search))
                    {
                        found=true;
                        System.out.println("");
                        wurData.printer(); //Display Record
                    }
                    tempStack.push(wurData);
                }
                while(!tempStack.isEmpty()) //restore order to the original stack
                {
                    wurStack.push(tempStack.pop());
                }
                if(!found)
                {
                    System.out.println("No record found for date "+search);
                    continue;
                }
                System.out.println("");
                
                //Record Query
                System.out.print("Enter Record ID for record you wish to update: ");
                String edit=TextInput.nextLine();
                
                //Finding record to be updated
                found=false;
                
                while(!wurStack.isEmpty())
                {
                    wurData = wurStack.pop();
                    if(wurData.getRecordID().equalsIgnoreCase(edit))
                    {
                        found=true;
                        //edit record
                        System.out.println("Fill the fields below to update the record.\nEnter -1 if you wish to not edit that field.");
                        System.out.print("Enter new duration (minute): ");
                        int newDur = NumInput.nextInt();
                        System.out.print("Enter new count : ");
                        int newCount= NumInput.nextInt();
                        NumInput.nextLine();
                        
                        if(newDur!=-1)
                            wurData.updateDuration(newDur);
                        if(newCount!=-1)
                            wurData.updateCountActivity(newCount);
                        
                        System.out.println("Data updated Successfully!\n");
                        tempStack.push(wurData);
                        break;
                    }
                    else
                    {
                        tempStack.push(wurData);
                    }
                }
                //restoring data to wurStack
                while(!tempStack.isEmpty())
                {
                    wurStack.push(tempStack.pop());
                }
                if(!found)
                {
                    System.out.println("No record found for ID "+edit);
                }
                
            }
            else if(menuOption==5) //Display Records Exceeding Limit
            {
                System.out.println("\n-----------------------------\nDisplay records Exceed Limit\n-----------------------------");
                
                while (!wurStack.isEmpty())
                {
                    wurData = wurStack.pop();
                    if (wurData.getActivityType().equalsIgnoreCase("Shower") && wurData.getWaterVolume() > 300.0)
                    {
                        System.out.println("- " + wurData.getRecordID());
                    }
                    if(wurData.getActivityType().equalsIgnoreCase("Dishwash") && wurData.getWaterVolume() > 500.0)
                    {
                        System.out.println("- " + wurData.getRecordID());
                    }
                    tempStack.push(wurData);
                }
                //restoring data to wurStack
                while(!tempStack.isEmpty())
                {
                    wurStack.push(tempStack.pop());
                }
                //Search Query
                System.out.print("\nEnter recordID to view the info: ");
                String search=TextInput.nextLine();
                
                //Search for Records
                boolean found=false;
                while(!wurStack.isEmpty())
                {
                    wurData = wurStack.pop();
                    if(wurData.getRecordID().equalsIgnoreCase(search))
                    {
                        found=true;
                        System.out.print("");
                        wurData.printer(); //Display Record
                        System.out.println("\n"+wurData.displayTip());
                    }
                    tempStack.push(wurData);
                }
                //restoring data to wurStack
                while(!tempStack.isEmpty())
                {
                    wurStack.push(tempStack.pop());
                }
                if(!found)
                {
                    System.out.println("No record found for Record ID "+search);
                    continue;
                }
            }
            else if(menuOption==6) //Undo Last Removal
            {
                System.out.println("\n--------------------\nUndo Last Removal\n--------------------");
                if(wurBinStack.isEmpty())
                {
                    System.out.println("\nNo deleted record found");
                }
                else
                {
                    System.out.print("\nAre you sure to undo last removal? (y/n): ");
                    char confirm=CharInput.next().charAt(0);
                    if(confirm=='Y' || confirm=='y')
                    {
                        wurStack.push(wurBinStack.pop());
                        
                        System.out.println("\nRecord restored successfully!");
                    }
                    else
                    {
                        System.out.println("Undo cancelled.");
                    }
                }
            }
        }
        System.out.println("Exiting Program");
    }
}