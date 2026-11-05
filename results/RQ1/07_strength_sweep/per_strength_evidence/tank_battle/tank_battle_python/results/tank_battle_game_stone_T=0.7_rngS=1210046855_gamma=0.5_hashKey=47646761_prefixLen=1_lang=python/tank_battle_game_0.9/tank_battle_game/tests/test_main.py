"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the method returns the expected string
    assert result == "Game cycle completed successfully"


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed as expected
    assert tank.x == initial_x + 0.1
    assert tank.y == initial_y + 0.1


def test_tank_firing():
    """Test that the Tank class can fire correctly."""
    tank = Tank()
    
    # Fire the tank
    result = tank.fire()
    
    # Verify the firing action returns the expected message
    assert result == "Tank fired a projectile"


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed as expected
    assert projectile.x == initial_x + 0.1
    assert projectile.y == initial_y + 0.1


def test_projectile_interaction():
    """Test that the Projectile class can interact correctly."""
    projectile = Projectile()
    
    # Interact with the environment
    result = projectile.interact()
    
    # Verify the interaction returns the expected message
    assert result == "Projectile interacted with environment"


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    
    # Test collision when objects are close enough
    tank_pos = (0.0, 0.0)
    proj_pos = (0.8, 0.8)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_game_state_update():
    """Test that the State class can update game state correctly."""
    state = State(initial_score=0, initial_health=100)
    
    # Update state with a collision
    result = state.update(collision_detected=True, projectile_fired=False, tank_moved=False)
    
    # Verify score and health were updated correctly
    assert result["score"] == 10
    assert result["health"] == 95
    assert result["game_over"] is False
    assert result["winner"] is None


def test_game_state_reset():
    """Test that the State class can reset to initial values."""
    state = State(initial_score=50, initial_health=50)
    
    # Modify the state
    state.update(collision_detected=True, projectile_fired=True, tank_moved=True)
    
    # Reset the state
    state.reset()
    
    # Verify the state was reset correctly
    current_state = state.get_state()
    assert current_state["score"] == 0
    assert current_state["health"] == 100
    assert current_state["game_over"] is False
    assert current_state["winner"] is None


def test_runtime_wiring():
    """Test that all components work together in the game flow."""
    # Create game instance
    game = Game()
    
    # Verify all components are accessible
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify the run method exists and can be called
    assert callable(getattr(game, 'run', None))
    
    # Execute the game cycle
    result = game.run()
    
    # Verify the result
    assert result == "Game cycle completed successfully"