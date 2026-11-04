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
    
    # Verify all components are properly instantiated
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
    tank.move(distance=1.0)
    
    # Verify position changed as expected
    assert tank.x == initial_x + 0.1
    assert tank.y == initial_y + 0.1


def test_tank_firing():
    """Test basic tank firing functionality."""
    tank = Tank()
    
    # Fire the tank and verify return value
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test basic projectile movement functionality."""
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
    """Test basic projectile interaction functionality."""
    projectile = Projectile()
    
    # Interact with environment and verify return value
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test non-colliding objects
    result = collision.detect(
        obj1_pos=(0.0, 0.0),
        obj1_size=(1.0, 1.0),
        obj2_pos=(2.0, 2.0),
        obj2_size=(1.0, 1.0)
    )
    assert result is False
    
    # Test colliding objects
    result = collision.detect(
        obj1_pos=(0.0, 0.0),
        obj1_size=(2.0, 2.0),
        obj2_pos=(1.0, 1.0),
        obj2_size=(2.0, 2.0)
    )
    assert result is True


def test_state_update():
    """Test basic game state update functionality."""
    state = State(score=0, round_number=1, game_over=False)
    
    # Update state with a hit event
    state.update(event='hit', points=10)
    
    # Verify score increased
    assert state.get_score() == 10
    
    # Update state with round end event
    state.update(event='round_end')
    
    # Verify round number increased
    assert state.get_round() == 2
    
    # Update state with game over event
    state.update(event='game_over')
    
    # Verify game over flag is set
    assert state.is_game_over() is True


def test_state_reset():
    """Test game state reset functionality."""
    state = State(score=100, round_number=5, game_over=True)
    
    # Reset the state
    state.update(event='reset')
    
    # Verify state was reset to defaults
    assert state.get_score() == 0
    assert state.get_round() == 1
    assert state.is_game_over() is False


def test_game_run_integration():
    """Test that the game run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")