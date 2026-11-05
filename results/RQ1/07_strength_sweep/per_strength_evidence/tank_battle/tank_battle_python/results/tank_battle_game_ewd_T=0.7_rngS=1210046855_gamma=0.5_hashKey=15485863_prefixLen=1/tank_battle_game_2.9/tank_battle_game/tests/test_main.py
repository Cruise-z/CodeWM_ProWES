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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(1.0)
    
    # Verify position changed (simplified movement logic)
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that tank can fire a projectile."""
    tank = Tank(x=10.0, y=10.0, direction=45.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    
    # Verify projectile starts at tank's position
    assert projectile.x == tank.x
    assert projectile.y == tank.y
    assert projectile.direction == tank.direction


def test_projectile_movement():
    """Test basic projectile movement."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed (simplified movement logic)
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0, speed=1.0)
    
    collision = Collision(detection_radius=1.0)
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # Should detect collision since distance is less than radius
    assert result is True


def test_game_state_management():
    """Test basic game state management."""
    state = State(initial_score=100, round_number=2)
    
    # Test initial state
    assert state.get_score() == 100
    assert state.get_round_number() == 2
    assert state.is_game_over() is False
    assert state.get_winner() == ""
    
    # Test state updates
    state.increment_score(50)
    assert state.get_score() == 150
    
    state.next_round()
    assert state.get_round_number() == 3
    
    state.set_game_over("Player1")
    assert state.is_game_over() is True
    assert state.get_winner() == "Player1"
    
    
def test_game_run_integration():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")