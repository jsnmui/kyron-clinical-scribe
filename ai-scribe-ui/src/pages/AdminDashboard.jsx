import Navbar from "../components/Navbar";
import AdminEncounterTable from "../components/AdminEncounterTable";
import ProviderManagement from "../components/ProviderManagement";
import TemplateManagement from "../components/TemplateManagement";

import "./AdminDashboard.css";


export default function AdminDashboard() {


    return (

        <>

            <Navbar />


            <div className="admin-dashboard">

                <h1>
                    Admin Dashboard
                </h1>



                <section>

                    <h2>
                        All Encounters
                    </h2>

                    <AdminEncounterTable />

                </section>



                <section>

                    <h2>
                        Provider Management
                    </h2>

                    <ProviderManagement />

                </section>




                <section>

                    <h2>
                        Note Templates
                    </h2>

                    <TemplateManagement />

                </section>


            </div>

        </>

    );

}