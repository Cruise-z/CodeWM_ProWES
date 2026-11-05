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
    """
    Test that the game can be instantiated and run without errors.
    
    This test ensures that all the core components can be imported
    and that the Game class can be instantiated and run successfully.
    """
    # Create an instance of the Game class
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that the game can be run (no exceptions should occur)
    # Note: This test doesn't actually run the full game loop,
    # but rather ensures the method exists and can be called
    try:
        # We're not actually calling game.run() here because it would
        # enter an infinite loop. Instead, we verify the method exists
        # and is callable.
        assert callable(getattr(game, 'run'))
    except AttributeError:
        assert False, "Game.run() method does not exist"


def test_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies that the collision detection logic works correctly
    with simple test cases.
    """
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (5, 0) - within collision range
    projectile = Projectile(position=(5.0, 0.0))
    
    # Create a collision detector
    collision = Collision()
    
    # Test collision detection when objects are close enough
    result = collision.detect(tank, projectile)
    assert result is True, "Tank and projectile should collide when distance < collision radius"
    
    # Create a projectile at position (15, 0) - outside collision range
    projectile_far = Projectile(position=(15.0, 0.0))
    
    # Test collision detection when objects are too far apart
    result = collision.detect(tank, projectile_far)
    assert result is False, "Tank and projectile should not collide when distance > collision radius"
    
    # Test collision detection with exact collision radius
    projectile_edge = Projectile(position=(10.0, 0.0))
    
    # Test collision detection when objects are exactly at collision radius
    result = collision.detect(tank, projectile_edge)
    assert result is True, "Tank and projectile should collide when distance = collision radius"


def test_game_state_update():
    """
    Test one small core rule: game state updates.
    
    This test verifies that the state management works correctly
    with simple test cases.
    """
    # Create a state manager
    state = State()
    
    # Verify initial state
    initial_data = state.game_data
    assert initial_data["score"] == 0
    assert initial_data["round_number"] == 1
    assert initial_data["game_over"] is False
    assert initial_data["winner"] is None
    
    # Update the state
    state.update()
    
    # Verify updated state
    updated_data = state.game_data
    assert updated_data["score"] == 10  # Score should increase by 10
    assert updated_data["round_number"] == 1  # Round number should remain the same
    assert updated_data["game_over"] is False  # Game should not be over yet
    assert updated_data["winner"] is None  # No winner yet
    
    # Update state multiple times to trigger win condition
    for _ in range(9):
        state.update()
    
    # Verify win condition is met
    final_data = state.game_data
    assert final_data["score"] == 100  # Score should reach 100
    assert final_data["game_over"] is True  # Game should be over
    assert final_data["winner"] == "Player"  # Player should be winner


def test_tank_movement():
    """
    Test that tank movement functionality exists and is accessible.
    """
    # Create a tank
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # Verify initial properties
    assert tank.position == (10.0, 20.0)
    assert tank.direction == 45.0
    
    # Verify that move method exists and is callable
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """
    Test that projectile movement functionality exists and is accessible.
    """
    # Create a projectile
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    
    # Verify initial properties
    assert projectile.position == (5.0, 15.0)
    assert projectile.velocity == (1.0, 2.0)
    
    # Verify that move method exists and is callable
    assert callable(getattr(projectile, 'move'))
    
    # Verify that interact method exists and is callable
    assert callable(getattr(projectile, 'interact'))