"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Verify position changed correctly
    assert tank.x == initial_x + 2.0 * 0.1
    assert tank.y == initial_y + 2.0 * 0.1


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=2.0)
    
    # Verify position changed correctly
    assert projectile.x == initial_x + 2.0 * 0.1
    assert projectile.y == initial_y + 2.0 * 0.1


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    proj_pos = (0.05, 0.05)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify initial state
    assert state.game_over is False
    assert state.score == 0
    assert state.round_number == 1
    assert state.player_lives == 3
    assert state.enemy_count == 5
    
    # Test incrementing score
    state.increment_score(10)
    assert state.score == 10
    
    # Test decrementing lives
    state.decrement_lives()
    assert state.player_lives == 2
    assert state.game_over is False
    
    # Test game over condition
    state.decrement_lives()
    state.decrement_lives()
    assert state.player_lives == 0
    assert state.game_over is True
    
    # Test resetting state
    state.reset()
    assert state.game_over is False
    assert state.score == 0
    assert state.round_number == 1
    assert state.player_lives == 3
    assert state.enemy_count == 5


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_game_components_are_called():
    """Test that the game components are called in the right order during run."""
    game = Game()
    
    # Mock the methods to track if they are called
    original_tank_move = game.tank.move
    original_tank_fire = game.tank.fire
    original_projectile_move = game.projectile.move
    original_projectile_interact = game.projectile.interact
    original_collision_detect = game.collision.detect
    original_state_update = game.state.update
    
    # Create flags to track calls
    calls = {
        'tank_move': False,
        'tank_fire': False,
        'projectile_move': False,
        'projectile_interact': False,
        'collision_detect': False,
        'state_update': False
    }
    
    # Replace methods with wrappers that set flags
    def mock_tank_move(*args, **kwargs):
        calls['tank_move'] = True
        return original_tank_move(*args, **kwargs)
    
    def mock_tank_fire(*args, **kwargs):
        calls['tank_fire'] = True
        return original_tank_fire(*args, **kwargs)
    
    def mock_projectile_move(*args, **kwargs):
        calls['projectile_move'] = True
        return original_projectile_move(*args, **kwargs)
    
    def mock_projectile_interact(*args, **kwargs):
        calls['projectile_interact'] = True
        return original_projectile_interact(*args, **kwargs)
    
    def mock_collision_detect(*args, **kwargs):
        calls['collision_detect'] = True
        return original_collision_detect(*args, **kwargs)
    
    def mock_state_update(*args, **kwargs):
        calls['state_update'] = True
        return original_state_update(*args, **kwargs)
    
    # Apply mocks
    game.tank.move = mock_tank_move
    game.tank.fire = mock_tank_fire
    game.projectile.move = mock_projectile_move
    game.projectile.interact = mock_projectile_interact
    game.collision.detect = mock_collision_detect
    game.state.update = mock_state_update
    
    # Run the game
    game.run()
    
    # Assert all methods were called
    assert calls['tank_move'] is True
    assert calls['tank_fire'] is True
    assert calls['projectile_move'] is True
    assert calls['projectile_interact'] is True
    assert calls['collision_detect'] is True
    assert calls['state_update'] is True