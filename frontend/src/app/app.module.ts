import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { ReactiveFormsModule, FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';

// Components


// Zone Components
import { ZoneListComponent } from './components/zone/zone-list/zone-list.component';
import { ZoneAddComponent } from './components/zone/zone-add/zone-add.component';
import { ZoneEditComponent } from './components/zone/zone-edit/zone-edit.component';

// Producteur Components
import { ProducteurListComponent } from './components/producteur/producteur-list/producteur-list.component';
import { ProducteurAddComponent } from './components/producteur/producteur-add/producteur-add.component';
import { ProducteurEditComponent } from './components/producteur/producteur-edit/producteur-edit.component';

// Transformateur Components
import { TransformateurListComponent } from './components/transformateur/transformateur-list/transformateur-list.component';
import { TransformateurAddComponent } from './components/transformateur/transformateur-add/transformateur-add.component';
import { TransformateurEditComponent } from './components/transformateur/transformateur-edit/transformateur-edit.component';

// UDA Components
import { UDAListComponent } from './components/uda/uda-list/uda-list.component';
import { UDAAddComponent } from './components/uda/uda-add/uda-add.component';
import { UDAEditComponent } from './components/uda/uda-edit/uda-edit.component';

// Rizerie Components
import { RizerieListComponent } from './components/rizerie/rizerie-list/rizerie-list.component';
import { RizerieAddComponent } from './components/rizerie/rizerie-add/rizerie-add.component';
import { RizerieEditComponent } from './components/rizerie/rizerie-edit/rizerie-edit.component';

// Paddy Components
import { PaddyListComponent } from './components/paddy/paddy-list/paddy-list.component';
import { PaddyAddComponent } from './components/paddy/paddy-add/paddy-add.component';
import { PaddyEditComponent } from './components/paddy/paddy-edit/paddy-edit.component';

// Transformation Components
import { TransformationListComponent } from './components/transformation/transformation-list/transformation-list.component';
import { TransformationAddComponent } from './components/transformation/transformation-add/transformation-add.component';
import { TransformationEditComponent } from './components/transformation/transformation-edit/transformation-edit.component';

// RizBlanc Components
import { RizblancListComponent } from './components/rizblanc/rizblanc-list/rizblanc-list.component';
import { RizblancAddComponent } from './components/rizblanc/rizblanc-add/rizblanc-add.component';
import { RizblancEditComponent } from './components/rizblanc/rizblanc-edit/rizblanc-edit.component';

// Acheteur Components
import { AcheteurListComponent } from './components/acheteur/acheteur-list/acheteur-list.component';
import { AcheteurAddComponent } from './components/acheteur/acheteur-add/acheteur-add.component';
import { AcheteurEditComponent } from './components/acheteur/acheteur-edit/acheteur-edit.component';

// Commercialisation Components
import { CommercialisationListComponent } from './components/commercialisation/commercialisation-list/commercialisation-list.component';
import { CommercialisationAddComponent } from './components/commercialisation/commercialisation-add/commercialisation-add.component';
import { CommercialisationEditComponent } from './components/commercialisation/commercialisation-edit/commercialisation-edit.component';
import {DashboardComponent} from "./components/dashboard-component/dashboard.component";
import {SidebarComponent} from "./components/sidebar-component/sidebar.component";

@NgModule({
    declarations: [
        AppComponent,
        DashboardComponent,
        SidebarComponent,

        // Zone
        ZoneListComponent,
        ZoneAddComponent,
        ZoneEditComponent,

        // Producteur
        ProducteurListComponent,
        ProducteurAddComponent,
        ProducteurEditComponent,

        // Transformateur
        TransformateurListComponent,
        TransformateurAddComponent,
        TransformateurEditComponent,

        // UDA
        UDAListComponent,
        UDAAddComponent,
        UDAEditComponent,

        // Rizerie
        RizerieListComponent,
        RizerieAddComponent,
        RizerieEditComponent,

        // Paddy
        PaddyListComponent,
        PaddyAddComponent,
        PaddyEditComponent,

        // Transformation
        TransformationListComponent,
        TransformationAddComponent,
        TransformationEditComponent,

        // RizBlanc
        RizblancListComponent,
        RizblancAddComponent,
        RizblancEditComponent,

        // Acheteur
        AcheteurListComponent,
        AcheteurAddComponent,
        AcheteurEditComponent,

        // Commercialisation
        CommercialisationListComponent,
        CommercialisationAddComponent,
        CommercialisationEditComponent
    ],
    imports: [
        BrowserModule,
        AppRoutingModule,
        HttpClientModule,
        ReactiveFormsModule,
        FormsModule,
        RouterModule
    ],
    providers: [],
    bootstrap: [AppComponent]
})
export class AppModule { }
