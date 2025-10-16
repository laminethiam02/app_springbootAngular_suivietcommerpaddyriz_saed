import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

// Components


// Zone Routes
import { ZoneListComponent } from './components/zone/zone-list/zone-list.component';
import { ZoneAddComponent } from './components/zone/zone-add/zone-add.component';
import { ZoneEditComponent } from './components/zone/zone-edit/zone-edit.component';

// Producteur Routes
import { ProducteurListComponent } from './components/producteur/producteur-list/producteur-list.component';
import { ProducteurAddComponent } from './components/producteur/producteur-add/producteur-add.component';
import { ProducteurEditComponent } from './components/producteur/producteur-edit/producteur-edit.component';

// Transformateur Routes
import { TransformateurListComponent } from './components/transformateur/transformateur-list/transformateur-list.component';
import { TransformateurAddComponent } from './components/transformateur/transformateur-add/transformateur-add.component';
import { TransformateurEditComponent } from './components/transformateur/transformateur-edit/transformateur-edit.component';

// UDA Routes
import { UDAListComponent } from './components/uda/uda-list/uda-list.component';
import { UDAAddComponent } from './components/uda/uda-add/uda-add.component';
import { UDAEditComponent } from './components/uda/uda-edit/uda-edit.component';

// Rizerie Routes
import { RizerieListComponent } from './components/rizerie/rizerie-list/rizerie-list.component';
import { RizerieAddComponent } from './components/rizerie/rizerie-add/rizerie-add.component';
import { RizerieEditComponent } from './components/rizerie/rizerie-edit/rizerie-edit.component';

// Paddy Routes
import { PaddyListComponent } from './components/paddy/paddy-list/paddy-list.component';
import { PaddyAddComponent } from './components/paddy/paddy-add/paddy-add.component';
import { PaddyEditComponent } from './components/paddy/paddy-edit/paddy-edit.component';

// Transformation Routes
import { TransformationListComponent } from './components/transformation/transformation-list/transformation-list.component';
import { TransformationAddComponent } from './components/transformation/transformation-add/transformation-add.component';
import { TransformationEditComponent } from './components/transformation/transformation-edit/transformation-edit.component';

// RizBlanc Routes
import { RizblancListComponent } from './components/rizblanc/rizblanc-list/rizblanc-list.component';
import { RizblancAddComponent } from './components/rizblanc/rizblanc-add/rizblanc-add.component';
import { RizblancEditComponent } from './components/rizblanc/rizblanc-edit/rizblanc-edit.component';

// Acheteur Routes

import { AcheteurAddComponent } from './components/acheteur/acheteur-add/acheteur-add.component';


// Commercialisation Routes
import { CommercialisationListComponent } from './components/commercialisation/commercialisation-list/commercialisation-list.component';
import { CommercialisationAddComponent } from './components/commercialisation/commercialisation-add/commercialisation-add.component';
import { CommercialisationEditComponent } from './components/commercialisation/commercialisation-edit/commercialisation-edit.component';
import {DashboardComponent} from "./components/dashboard-component/dashboard.component";
import {AcheteurListComponent} from "./components/acheteur/acheteur-list/acheteur-list.component";
import {AcheteurEditComponent} from "./components/acheteur/acheteur-edit/acheteur-edit.component";

const routes: Routes = [
    { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
    { path: 'dashboard', component: DashboardComponent },

    // Zones
    { path: 'zones', component: ZoneListComponent },
    { path: 'zones/add', component: ZoneAddComponent },
    { path: 'zones/edit/:id', component: ZoneEditComponent },

    // Producteurs
    { path: 'producteurs', component: ProducteurListComponent },
    { path: 'producteurs/add', component: ProducteurAddComponent },
    { path: 'producteurs/edit/:id', component: ProducteurEditComponent },

    // Transformateurs
    { path: 'transformateurs', component: TransformateurListComponent },
    { path: 'transformateurs/add', component: TransformateurAddComponent },
    { path: 'transformateurs/edit/:id', component: TransformateurEditComponent },

    // UDAs
    { path: 'udas', component: UDAListComponent },
    { path: 'udas/add', component: UDAAddComponent },
    { path: 'udas/edit/:id', component: UDAEditComponent },

    // Rizeries
    { path: 'rizeries', component: RizerieListComponent },
    { path: 'rizeries/add', component: RizerieAddComponent },
    { path: 'rizeries/edit/:id', component: RizerieEditComponent },

    // Paddies
    { path: 'paddies', component: PaddyListComponent },
    { path: 'paddies/add', component: PaddyAddComponent },
    { path: 'paddies/edit/:id', component: PaddyEditComponent },

    // Transformations
    { path: 'transformations', component: TransformationListComponent },
    { path: 'transformations/add', component: TransformationAddComponent },
    { path: 'transformations/edit/:id', component: TransformationEditComponent },

    // RizBlanc
    { path: 'rizblanc', component: RizblancListComponent },
    { path: 'rizblanc/add', component: RizblancAddComponent },
    { path: 'rizblanc/edit/:id', component: RizblancEditComponent },

    // Acheteurs
    { path: 'acheteurs', component: AcheteurListComponent },
    { path: 'acheteurs/add', component: AcheteurAddComponent },
    { path: 'acheteurs/edit/:id', component: AcheteurEditComponent },

    // Commercialisations
    { path: 'commercialisations', component: CommercialisationListComponent },
    { path: 'commercialisations/add', component: CommercialisationAddComponent },
    { path: 'commercialisations/edit/:id', component: CommercialisationEditComponent },

    // Default route
    { path: '**', redirectTo: '/dashboard' }
];

@NgModule({
    imports: [RouterModule.forRoot(routes)],
    exports: [RouterModule]
})
export class AppRoutingModule { }
