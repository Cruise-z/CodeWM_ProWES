"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object can be initialized successfully."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_game_components_exist():
    """Test that all required components are properly created in the Game."""
    game = Game()
    
    # Check that all components are instantiated
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_collision_detection_returns_boolean():
    """Test that the collision detection returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_management_methods_exist():
    """Test that State class has all expected methods."""
    state = State()
    
    # Test that all expected methods exist and are callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    assert hasattr(state, 'get_score')
    assert callable(getattr(state, 'get_score'))
    
    assert hasattr(state, 'get_round_number')
    assert callable(getattr(state, 'get_round_number'))
    
    assert hasattr(state, 'is_game_over')
    assert callable(getattr(state, 'is_game_over'))
    
    assert hasattr(state, 'get_winner')
    assert callable(getattr(state, 'get_winner'))
    
    assert hasattr(state, 'set_score')
    assert callable(getattr(state, 'set_score'))
    
    assert hasattr(state, 'increment_round')
    assert callable(getattr(state, 'increment_round'))
    
    assert hasattr(state, 'set_game_over')
    assert callable(getattr(state, 'set_game_over'))
    
    assert hasattr(state, 'set_winner')
    assert callable(getattr(state, 'set_winner'))


def test_state_getters_return_correct_types():
    """Test that State getters return expected types."""
    state = State()
    
    # Test initial values
    assert isinstance(state.get_score(), int)
    assert isinstance(state.get_round_number(), int)
    assert isinstance(state.is_game_over(), bool)
    assert state.get_winner() is None


def test_state_setters_work():
    """Test that State setters work correctly."""
    state = State()
    
    # Test setting score
    state.set_score(100)
    assert state.get_score() == 100
    
    # Test incrementing round
    state.increment_round()
    assert state.get_round_number() == 2
    
    # Test setting game over
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Test setting winner
    state.set_winner("Player 1")
    assert state.get_winner() == "Player 1"


def test_tank_movement_and_firing_methods_exist():
    """Test that Tank class has all expected methods."""
    tank = Tank()
    
    # Test that all expected methods exist and are callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction_methods_exist():
    """Test that Projectile class has all expected methods."""
    projectile = Projectile()
    
    # Test that all expected methods exist and are callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_game_run_method_executes_without_error():
    """Test that the Game run method executes without throwing an exception."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_protocol_compliance_basic_wiring():
    """Test basic protocol compliance by ensuring all modules can be imported and used together."""
    # Import and instantiate all components
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they can all be used together
    assert game is not None
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Verify the game can use them
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify the game can execute its core methods
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))
    
    # Verify the core rule (collision detection) works
    collision_result = collision.detect()
    assert isinstance(collision_result, bool)
    
    # Verify state management works
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    assert state.is_game_over() is False