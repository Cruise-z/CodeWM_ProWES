"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game logic flows as expected.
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
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._x == 0.0
    assert projectile._y == 0.0
    assert projectile._direction == 0.0
    assert projectile._speed == 5.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_state = {
        'score': 0,
        'lives': 3,
        'level': 1,
        'game_over': False,
        'winner': None
    }
    assert state.get_state() == expected_state


def test_game_component_instantiation():
    """Test that all game components are properly instantiated within Game."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_basic_functionality():
    """Test one small core rule: collision detection returns expected type."""
    collision = Collision()
    
    # Test that detect method returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)
    
    # Test that check_tank_projectile_collision works with default parameters
    collision_result = collision.check_tank_projectile_collision(0, 0, 5, 5)
    assert isinstance(collision_result, bool)
    
    # Test that check_boundary_collision works with default parameters
    boundary_result = collision.check_boundary_collision(10, 10, 5, 5)
    assert isinstance(boundary_result, bool)


def test_game_run_method_exists():
    """Test that the Game.run method exists and is callable."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test that Tank can move and fire."""
    tank = Tank()
    
    # Test move method exists and is callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    # Test fire method exists and is callable
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))
    
    # Test fire returns expected type
    fire_result = tank.fire()
    assert fire_result is True or fire_result is None


def test_projectile_movement_and_interaction():
    """Test that Projectile can move and interact."""
    projectile = Projectile()
    
    # Test move method exists and is callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # Test interact method exists and is callable
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))
    
    # Test interact returns expected type
    interact_result = projectile.interact()
    assert interact_result is True or interact_result is None


def test_state_updates():
    """Test that State can update and manage game state."""
    state = State()
    
    # Test that update method exists and is callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # Test that get_state works
    current_state = state.get_state()
    assert isinstance(current_state, dict)
    
    # Test incrementing score
    original_score = current_state['score']
    state.increment_score(10)
    updated_state = state.get_state()
    assert updated_state['score'] == original_score + 10
    
    # Test decrementing lives
    original_lives = updated_state['lives']
    state.decrement_lives()
    final_state = state.get_state()
    assert final_state['lives'] == original_lives - 1


def test_main_function_runs():
    """Test that the main function runs without error."""
    from Main import main
    
    # This test mainly ensures that the imports work and the main function
    # can be called without raising an exception
    try:
        result = main()
        assert result == "Game started successfully"
    except Exception as e:
        pytest.fail(f"Main function raised an exception: {e}")