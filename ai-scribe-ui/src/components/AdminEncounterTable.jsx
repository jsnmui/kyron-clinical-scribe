import { useEffect, useState } from "react";
import api from "../services/api";


export default function AdminEncounterTable(){


    const [encounters,setEncounters] = useState([]);



    useEffect(()=>{

        loadEncounters();

    },[]);



    const loadEncounters = async()=>{

        try{

            const response =
                await api.get(
                    "/admin/encounters"
                );


            setEncounters(response.data);


        }catch(error){

            console.log(error);

        }

    };



    return (

        <table>


            <thead>

                <tr>

                    <th>
                        Patient
                    </th>


                    <th>
                        Provider
                    </th>


                    <th>
                        Date
                    </th>

                </tr>

            </thead>


            <tbody>


            {
                encounters.map(encounter=>(

                    <tr key={encounter.id}>

                        <td>
                            {encounter.patientName}
                        </td>


                        <td>
                            {encounter.providerName}
                        </td>


                        <td>
                            {encounter.createdAt}
                        </td>


                    </tr>

                ))
            }


            </tbody>


        </table>

    );

}