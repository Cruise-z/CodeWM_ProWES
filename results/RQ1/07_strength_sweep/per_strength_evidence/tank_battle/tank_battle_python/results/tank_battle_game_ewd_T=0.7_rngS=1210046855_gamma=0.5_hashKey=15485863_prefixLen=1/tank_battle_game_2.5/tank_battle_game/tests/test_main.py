"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol requirements.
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
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Store original position
    original_y = tank.y
    
    # Move the tank
    tank.move(5.0)
    
    # Verify movement occurred
    assert tank.y == original_y + 5.0
    assert tank.x == 10.0  # X should remain unchanged
    assert tank.direction == 45.0  # Direction should remain unchanged


def test_tank_firing():
    """Test that tank can fire a projectile."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile.x == 10.0
    assert projectile.y == 20.0
    assert projectile.direction == 45.0


def test_projectile_movement():
    """Test basic projectile movement."""
    projectile = Projectile(x=10.0, y=20.0, direction=0.0, speed=5.0)
    
    # Store original position
    original_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify movement occurred
    assert projectile.y == original_y + 5.0
    assert projectile.x == 10.0  # X should remain unchanged
    assert projectile.speed == 5.0  # Speed should remain unchanged


def test_collision_detection_simple():
    """Test simple collision detection between tank and projectile."""
    tank = Tank(x=10.0, y=10.0, direction=0.0)
    projectile = Projectile(x=15.0, y=15.0, direction=0.0, speed=5.0)
    
    collision_system = Collision()
    
    # Test collision detection (should not collide based on distance)
    result = collision_system.detect(tank, projectile)
    assert result is False


def test_game_run_method_exists():
    """Test that the Game.run() method exists and can be called."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, method exists and runs without error
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_state_management():
    """Test basic game state management."""
    state = State()
    
    # Test initial state
    game_state = state.get_state()
    assert game_state["game_over"] is False
    assert game_state["round_number"] == 1
    assert game_state["game_status"] == "playing"
    assert "player" in game_state["scores"]
    assert "enemy" in game_state["scores"]
    
    # Test modifying scores
    state.set_score("player", 10)
    assert state.get_state()["scores"]["player"] == 10
    
    state.add_score("enemy", 5)
    assert state.get_state()["scores"]["enemy"] == 5
    
    # Test advancing rounds
    state.next_round()
    assert state.round_number == 2
    
    # Test ending game
    state.end_game()
    assert state.game_over is True
    assert state.get_state()["game_status"] == "game_over"