"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the main game components can be instantiated and wired together."""
    # Create all game components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Create the main game object
    game = Game()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile') 
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify component types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_collision_rule():
    """Test one small core rule: collision detection between tank and projectile."""
    # Create collision detector
    collision = Collision()
    
    # Test case 1: Collision occurs (distance < radii sum)
    tank_pos = (0.0, 0.0)
    proj_pos = (0.8, 0.0)
    result = collision.detect(tank_pos, proj_pos, tank_radius=1.0, projectile_radius=0.5)
    assert result is True
    
    # Test case 2: No collision (distance > radii sum)  
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos, tank_radius=1.0, projectile_radius=0.5)
    assert result is False
    
    # Test case 3: Collision at exact boundary
    tank_pos = (0.0, 0.0)
    proj_pos = (1.5, 0.0)
    result = collision.detect(tank_pos, proj_pos, tank_radius=1.0, projectile_radius=0.5)
    assert result is True


def test_core_state_update():
    """Test one small core rule: game state updates."""
    # Create state manager
    state = State()
    
    # Initial state check
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round_number"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with collision
    state.update(collision_detected=True)
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Update state with tank destruction
    state.update(tank_destroyed=True)
    updated_state = state.get_state()
    assert updated_state["health"] == 75
    
    # Reset state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["round_number"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_tank_movement_and_firing():
    """Test tank movement and firing functionality."""
    tank = Tank(x=1.0, y=2.0, direction=45.0)
    
    # Test movement (should not raise exceptions)
    tank.move(distance=2.0)
    
    # Test firing (should return expected value)
    result = tank.fire()
    assert result == "Projectile fired"


def test_projectile_movement_and_interaction():
    """Test projectile movement and interaction functionality."""
    projectile = Projectile(x=1.0, y=2.0, velocity_x=1.0, velocity_y=1.0)
    
    # Test movement (should not raise exceptions)
    projectile.move(time_step=1.0)
    
    # Test interaction (should return expected value)
    result = projectile.interact()
    assert result == "Interaction completed"