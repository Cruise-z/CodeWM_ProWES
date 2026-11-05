"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
from pathlib import Path

# Add the project root to the Python path to enable imports
project_root = Path(__file__).parent.parent
sys.path.insert(0, str(project_root))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that all the core modules can be imported and that
    the basic runtime wiring works as expected.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of game components
    game = Game()
    assert game is not None
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_basic_functionality():
    """
    Test one small core rule functionality.
    
    This test verifies a basic rule: when a tank fires, it should set 
    its firing state to True.
    """
    # Create a tank instance
    tank = Tank()
    
    # Initially, tank should not be firing
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # After firing, tank should be firing
    assert tank._is_firing is True


def test_game_run_method():
    """
    Test that the game run method executes without error.
    
    This test ensures that the main game loop can execute successfully
    with all components properly wired.
    """
    # Create a game instance
    game = Game()
    
    # Run the game once - this should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game is running"


def test_projectile_movement():
    """
    Test projectile movement functionality.
    
    This test verifies that projectiles move when activated.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Initially, projectile should not be active
    assert projectile._is_active is False
    
    # Activate the projectile
    projectile._is_active = True
    
    # Store initial position
    initial_position = projectile._position
    
    # Move the projectile
    projectile.move()
    
    # Verify that position changed
    assert projectile._position != initial_position
    
    # Verify that projectile is still active after moving
    assert projectile._is_active is True


def test_collision_detection():
    """
    Test collision detection basic functionality.
    
    This test verifies that the collision detection system can be instantiated
    and called without errors.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Verify the instance was created
    assert collision is not None
    
    # Call detect method - should not raise an exception
    result = collision.detect()
    
    # Verify the return type
    assert isinstance(result, bool)


def test_game_state_update():
    """
    Test game state update functionality.
    
    This test verifies that the game state can be updated and that
    basic state changes work as expected.
    """
    # Create a state manager instance
    state = State()
    
    # Verify initial state
    assert state._game_state["score"] == 0
    assert state._game_state["round"] == 1
    assert state._game_state["is_game_over"] is False
    assert state._game_state["winner"] is None
    
    # Update the state
    state.update()
    
    # Verify that score increased
    assert state._game_state["score"] == 10
    
    # Verify that round hasn't changed yet
    assert state._game_state["round"] == 1
    
    # Update multiple times to trigger round advancement
    for _ in range(4):
        state.update()
    
    # Verify that round advanced
    assert state._game_state["round"] == 2
    
    # Update enough times to trigger game over
    for _ in range(30):
        state.update()
    
    # Verify that game is over and winner is set
    assert state._game_state["is_game_over"] is True
    assert state._game_state["winner"] == "Player"