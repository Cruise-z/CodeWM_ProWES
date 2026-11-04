"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It ensures that the game components
can be imported and instantiated correctly, and that the core collision
detection logic works as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the main game components can be imported and instantiated.
    
    This test verifies the basic runtime wiring by ensuring that all
    required classes can be imported and instantiated without errors.
    """
    # Test that we can import and instantiate the main Game class
    game = Game()
    assert game is not None
    
    # Test that we can import and instantiate individual components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that components are properly initialized
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None


def test_collision_detection_basic():
    """
    Test basic collision detection functionality.
    
    This test verifies that the collision detection logic works correctly
    with simple test cases involving a tank and projectiles at known positions.
    """
    # Create a collision detector
    collision_detector = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create projectiles at various positions
    # Projectile at same position as tank (should collide)
    projectile_same_pos = Projectile(position=(0.0, 0.0))
    
    # Projectile at collision distance (should collide)
    projectile_collision_dist = Projectile(position=(10.0, 0.0))
    
    # Projectile at greater than collision distance (should not collide)
    projectile_no_collision = Projectile(position=(15.0, 0.0))
    
    # Test with all projectiles
    projectiles = [
        projectile_same_pos,
        projectile_collision_dist,
        projectile_no_collision
    ]
    
    # Run collision detection
    collisions = collision_detector.detect(tank, projectiles)
    
    # Verify results
    # Should have 2 collisions: same position and collision distance
    assert len(collisions) == 2
    
    # Check that both collisions involve the correct indices
    # First collision should be with projectile at index 0 (same position)
    assert collisions[0][0] == 0  # projectile index
    assert collisions[0][1] == 0  # tank index
    
    # Second collision should be with projectile at index 1 (collision distance)
    assert collisions[1][0] == 1  # projectile index
    assert collisions[1][1] == 0  # tank index


def test_game_run_method():
    """
    Test that the game run method executes without error.
    
    This test ensures that the main game loop method can be called
    without throwing exceptions, verifying basic integration.
    """
    # Create a game instance
    game = Game()
    
    # Call the run method - this should not raise an exception
    # Note: This test doesn't actually test game logic since run() 
    # is stubbed in the current implementation
    try:
        game.run()
        # If we reach here, the method executed without raising an exception
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_state_update_basic():
    """
    Test basic game state update functionality.
    
    This test verifies that the state management component can update
    game state correctly based on provided inputs.
    """
    # Create a state manager
    state_manager = State()
    
    # Create a tank and some projectiles
    tank = Tank()
    projectiles = [Projectile(), Projectile()]
    
    # Create some mock collisions
    collisions = [(0, 0), (1, 0)]  # Two collisions
    
    # Update the state
    state_manager.update(tank, projectiles, collisions)
    
    # Check that score was updated
    state_data = state_manager.get_state_data()
    assert state_data["score"] == 2  # 2 collisions should increase score by 2
    
    # Reset state and verify
    state_manager.reset()
    state_data = state_manager.get_state_data()
    assert state_data["score"] == 0
    assert state_data["round_number"] == 1
    assert state_data["game_running"] == True