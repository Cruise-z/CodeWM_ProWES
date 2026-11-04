"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_exist():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_methods_exist():
    """Test that Tank has the required methods."""
    tank = Tank()
    
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    
    # Test that methods are callable
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_methods_exist():
    """Test that Projectile has the required methods."""
    projectile = Projectile()
    
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    
    # Test that methods are callable
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_methods_exist():
    """Test that Collision has the required methods."""
    collision = Collision()
    
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_methods_exist():
    """Test that State has the required methods."""
    state = State()
    
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert hasattr(state, 'increment_score')
    assert hasattr(state, 'decrement_health')
    assert hasattr(state, 'next_round')
    assert hasattr(state, 'end_game')
    
    # Test that methods are callable
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))
    assert callable(getattr(state, 'increment_score'))
    assert callable(getattr(state, 'decrement_health'))
    assert callable(getattr(state, 'next_round'))
    assert callable(getattr(state, 'end_game'))


def test_game_run_method():
    """Test that the Game.run() method executes without raising exceptions."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If no exception, test passes
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test with no collisions
    result = collision.detect((0.0, 0.0), (5.0, 5.0))
    assert result is False
    
    # Test with tank collision (distance < threshold)
    result = collision.detect((0.0, 0.0), (0.5, 0.0))
    assert result is True
    
    # Test with obstacle collision (distance < threshold)
    result = collision.detect((0.0, 0.0), (0.3, 0.0), [(0.5, 0.0)])
    assert result is True


def test_state_update():
    """Test that State.update() executes without raising exceptions."""
    state = State()
    
    # This should not raise any exceptions
    try:
        state.update()
        assert True  # If no exception, test passes
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_state_get_set_functions():
    """Test State get and set functions work correctly."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    assert "score" in initial_state
    assert "health" in initial_state
    assert "round" in initial_state
    assert "game_over" in initial_state
    
    # Set new state
    new_state = {"score": 100, "health": 50, "round": 2, "game_over": True}
    state.set_state(new_state)
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["health"] == 50
    assert updated_state["round"] == 2
    assert updated_state["game_over"] is True


def test_state_score_operations():
    """Test State score increment and decrement operations."""
    state = State()
    
    # Test increment score
    initial_score = state.get_state()["score"]
    state.increment_score(10)
    new_score = state.get_state()["score"]
    assert new_score == initial_score + 10
    
    # Test decrement health
    initial_health = state.get_state()["health"]
    state.decrement_health(20)
    new_health = state.get_state()["health"]
    assert new_health == initial_health - 20
    
    # Test health doesn't go below zero
    state.decrement_health(200)  # More than current health
    final_health = state.get_state()["health"]
    assert final_health == 0


def test_state_round_and_game_over():
    """Test State round advancement and game over functionality."""
    state = State()
    
    # Test next round
    initial_round = state.get_state()["round"]
    state.next_round()
    new_round = state.get_state()["round"]
    assert new_round == initial_round + 1
    
    # Test end game
    state.end_game()
    assert state.get_state()["game_over"] is True