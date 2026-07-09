import {useEffect,useState} from "react";
import api from "../services/api";


export default function NoteVersionHistory({
    encounterId
}){


    const [versions,setVersions]=useState([]);



    useEffect(()=>{

        loadVersions();

    },[encounterId]);



    const loadVersions=async()=>{

        const response =
            await api.get(
                `/provider/encounters/${encounterId}/versions`
            );


        setVersions(response.data);

    };



    return (

        <div>

            <h3>
                Note History
            </h3>


            {
                versions.map(version=>(

                    <div key={version.versionNumber}>


                        <p>
                            Version:
                            {version.versionNumber}
                        </p>


                        <p>
                            Saved By:
                            {version.savedBy}
                        </p>


                        <p>
                            Date:
                            {version.createdAt}
                        </p>


                        <pre>
                            {version.soapNote}
                        </pre>


                        <hr/>

                    </div>

                ))
            }


        </div>

    );

}