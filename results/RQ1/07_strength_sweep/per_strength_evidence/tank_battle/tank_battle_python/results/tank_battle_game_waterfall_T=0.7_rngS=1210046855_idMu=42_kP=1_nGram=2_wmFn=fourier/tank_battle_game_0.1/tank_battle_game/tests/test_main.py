"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized correctly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_collision_detection_basic():
    """
    Test the basic collision detection functionality.
    
    This tests one small core rule: collision detection between two objects.
    """
    # Create a collision detector
    collision = Collision()
    
    # Test case 1: Objects far apart (should not collide)
    pos1 = (0.0, 0.0)
    pos2 = (20.0, 0.0)
    result = collision.check_collision_between(pos1, pos2)
    assert result is False
    
    # Test case 2: Objects close together (should collide)
    pos1 = (0.0, 0.0)
    pos2 = (5.0, 0.0)
    result = collision.check_collision_between(pos1, pos2)
    assert result is True
    
    # Test case 3: Objects at exact same position (should collide)
    pos1 = (10.0, 10.0)
    pos2 = (10.0, 10.0)
    result = collision.check_collision_between(pos1, pos2)
    assert result is True


def test_state_update_game_over():
    """
    Test that the game state updates correctly when health reaches zero.
    
    This tests one small core rule: game over condition based on health.
    """
    # Create a state manager
    state = State()
    
    # Initially game should not be over
    assert state.game_over is False
    assert state.winner == ""
    
    # Set health to zero
    state.health = 0
    
    # Update state
    state.update()
    
    # Verify game over condition
    assert state.game_over is True
    assert state.winner == "Enemy"


def test_state_update_win_condition():
    """
    Test that the game state updates correctly when score reaches 1000.
    
    This tests one small core rule: win condition based on score.
    """
    # Create a state manager
    state = State()
    
    # Initially game should not be over
    assert state.game_over is False
    assert state.winner == ""
    
    # Set score to 1000
    state.score = 1000
    
    # Update state
    state.update()
    
    # Verify win condition
    assert state.game_over is True
    assert state.winner == "Player"


def test_game_run_method_exists():
    """
    Test that the Game class has a run method that can be called.
    
    This verifies the basic runtime wiring of the main game loop.
    """
    # Create a game instance
    game = Game()
    
    # Verify that run method exists and can be called without error
    try:
        game.run()
        assert True  # If no exception is raised, test passes
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")