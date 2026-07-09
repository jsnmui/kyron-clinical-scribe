import { useEffect, useState } from "react";
import api from "../services/api";


export default function ProviderManagement(){


    const [providers, setProviders] = useState([]);

    const [username, setUsername] = useState("");

    const [password, setPassword] = useState("");

    const [message, setMessage] = useState("");



    useEffect(() => {

        loadProviders();

    }, []);




    const loadProviders = async () => {

        try {

            const response =
                await api.get("/admin/providers");


            setProviders(response.data);


        } catch(error) {

            console.log(error);

        }

    };




    const addProvider = async () => {


        try {


            await api.post(
                "/admin/providers",
                {
                    username,
                    password,
                    role:"PROVIDER"
                }
            );


            setMessage(
                "Provider added successfully"
            );


            setUsername("");

            setPassword("");


            loadProviders();


        } catch(error) {


            console.log(error);


            setMessage(
                "Failed to add provider"
            );

        }

    };





    const deactivateProvider = async(id)=>{


        try {


            await api.put(
                `/admin/providers/${id}/deactivate`
            );


            loadProviders();


        } catch(error){

            console.log(error);

        }

    };





    return (

        <div>


            <h3>
                Add Provider
            </h3>


            <input

                placeholder="Username"

                value={username}

                onChange={(e)=>
                    setUsername(e.target.value)
                }

            />


            <br/>


            <input

                placeholder="Password"

                type="password"

                value={password}

                onChange={(e)=>
                    setPassword(e.target.value)
                }

            />


            <br/>


            <button onClick={addProvider}>
                Add Provider
            </button>



            <p>
                {message}
            </p>




            <h3>
                Provider List
            </h3>




            <table>


                <thead>

                <tr>

                    <th>
                        Username
                    </th>

                    <th>
                        Role
                    </th>

                    <th>
                        Status
                    </th>

                    <th>
                        Action
                    </th>


                </tr>

                </thead>



                <tbody>


                {
                    providers.map(provider => (


                        <tr key={provider.id}>


                            <td>
                                {provider.username}
                            </td>


                            <td>
                                {provider.role}
                            </td>


                            <td>
                                {
                                    provider.active
                                    ?
                                    "Active"
                                    :
                                    "Inactive"
                                }
                            </td>



                            <td>


                            {
                                provider.active &&

                                <button
                                    onClick={() =>
                                        deactivateProvider(
                                            provider.id
                                        )
                                    }
                                >
                                    Deactivate
                                </button>

                            }


                            </td>


                        </tr>


                    ))
                }


                </tbody>


            </table>



        </div>

    );

}