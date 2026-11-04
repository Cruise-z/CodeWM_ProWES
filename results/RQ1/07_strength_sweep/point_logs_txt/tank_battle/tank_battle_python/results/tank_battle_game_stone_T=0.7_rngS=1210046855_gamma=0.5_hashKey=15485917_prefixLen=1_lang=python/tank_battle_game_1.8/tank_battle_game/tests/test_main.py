"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core rule functionality
of the tank battle game works as expected according to the protocol.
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify that the method returns the expected string
    assert result == "Game is running"


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(5.0, 5.0))
    
    # Test that tank can be created with a position
    assert tank._position == (5.0, 5.0)
    
    # Test movement (should not raise exception)
    tank.move(distance=2.0)
    
    # Test firing (should not raise exception)
    tank.fire()


def test_projectile_movement():
    """Test projectile movement functionality."""
    projectile = Projectile(
        position=(0.0, 0.0),
        velocity=(1.0, 1.0)
    )
    
    # Verify initial state
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Test movement
    projectile.move(time_step=1.0)
    
    # After moving, position should be updated
    assert projectile._position == (1.0, 1.0)


def test_collision_detection():
    """Test collision detection between tank and projectile."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 0.0), velocity=(0.0, 0.0))
    
    collision = Collision()
    
    # Test collision detection - should return True since distance is 1.0
    # which is less than sum of radii (1.0 + 0.5 = 1.5)
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    expected_initial = {
        "score": 0,
        "health": 100,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert initial_state == expected_initial
    
    # Test updating state
    state.update()
    
    # Test resetting state
    state.reset()
    reset_state = state.get_state()
    assert reset_state == expected_initial


def test_runtime_wiring():
    """Test that all modules can be imported and connected correctly."""
    # Import all modules to ensure they can be imported without issues
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify everything works together
    game = Game()
    assert game is not None
    
    # Verify that the game components are accessible
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None