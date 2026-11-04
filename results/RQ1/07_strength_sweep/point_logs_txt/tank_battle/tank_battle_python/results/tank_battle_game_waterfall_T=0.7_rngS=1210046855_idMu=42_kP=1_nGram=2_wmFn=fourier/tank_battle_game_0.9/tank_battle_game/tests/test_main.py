"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify all components are created
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Test moving the tank
    tank.move(5.0, 10.0)
    assert tank.x == 15.0
    assert tank.y == 30.0
    assert tank.direction == 45.0


def test_tank_firing():
    """Test tank firing functionality with cooldown."""
    tank = Tank(x=100.0, y=100.0, direction=90.0)
    
    # First fire should work
    projectile_params = tank.fire()
    assert projectile_params is not None
    assert projectile_params[0] == 100.0  # x coordinate
    assert projectile_params[1] == 100.0  # y coordinate
    assert projectile_params[2] == 90.0   # direction
    
    # Second fire should not work due to cooldown
    projectile_params = tank.fire()
    assert projectile_params is None


def test_projectile_movement():
    """Test projectile movement based on direction."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=10.0)
    
    # Move projectile east (0 degrees)
    projectile.activate(0.0, 0.0, 0.0)
    projectile.update()
    
    # Should move 10 units in x direction
    assert abs(projectile.x - 10.0) < 0.001
    assert abs(projectile.y) < 0.001


def test_collision_detection():
    """Test collision detection between tank and projectile."""
    tank = Tank(x=100.0, y=100.0)
    projectile = Projectile(x=115.0, y=100.0, direction=0.0, speed=10.0)
    
    # Activate projectile
    projectile.activate(115.0, 100.0, 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Should detect collision (distance is 15, tank radius 20, projectile radius 5)
    result = collision.detect_tank_projectile_collision(tank, projectile)
    assert result is True


def test_game_state_update():
    """Test basic game state update functionality."""
    # Create game components
    tank = Tank(x=50.0, y=50.0)
    projectile = Projectile(x=60.0, y=50.0, direction=0.0, speed=10.0)
    
    # Activate projectile
    projectile.activate(60.0, 50.0, 0.0)
    
    # Create state manager
    state = State()
    
    # Add entities to state
    state.add_tank("tank1", tank)
    state.add_projectile("proj1", projectile)
    
    # Update state
    state.update(
        tanks={"tank1": tank},
        projectiles={"proj1": projectile},
        boundary_width=800.0,
        boundary_height=600.0
    )
    
    # Check that projectile was deactivated due to collision
    assert projectile.active is False
    # Check that score was updated
    assert state.score == 10


def test_runtime_wiring():
    """Test that all modules can be imported and connected correctly."""
    # Import all modules to ensure they can be imported without errors
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify they work together
    game = Game()
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)