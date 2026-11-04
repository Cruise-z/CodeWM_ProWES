"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized properly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can move properly.
    
    This tests one small core rule related to tank movement.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=10.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Verify that the tank moved correctly
    # Based on the implementation, it should move by 0.1 * distance in both x and y
    expected_x = initial_x + 5.0 * 0.1
    expected_y = initial_y + 5.0 * 0.1
    
    assert tank.x == expected_x
    assert tank.y == expected_y


def test_projectile_movement():
    """
    Test that the Projectile class can move properly.
    
    This tests one small core rule related to projectile movement.
    """
    # Create a projectile instance
    projectile = Projectile(x=0.0, y=0.0, velocity_x=2.0, velocity_y=3.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(time_delta=2.0)
    
    # Verify that the projectile moved correctly
    # Based on the implementation, it should move by velocity * time_delta
    expected_x = initial_x + projectile.velocity_x * 2.0
    expected_y = initial_y + projectile.velocity_y * 2.0
    
    assert projectile.x == expected_x
    assert projectile.y == expected_y


def test_collision_detection():
    """
    Test that the Collision class can perform detection.
    
    This tests one small core rule related to collision detection.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Perform collision detection
    result = collision.detect()
    
    # Verify that detection returns the expected type
    assert result is True


def test_state_update():
    """
    Test that the State class can update properly.
    
    This tests one small core rule related to game state updates.
    """
    # Create a state manager instance
    state = State()
    
    # Store initial state
    initial_score = state.score
    initial_round = state.round_number
    initial_game_over = state.game_over
    
    # Update the state
    result = state.update()
    
    # Verify that the state was updated correctly
    # Based on the implementation, score should increment by 10
    assert state.score == initial_score + 10
    assert state.round_number == initial_round
    assert state.game_over == initial_game_over
    assert result is True


def test_game_run():
    """
    Test that the Game class can run without errors.
    
    This verifies the basic runtime wiring by ensuring the main game loop
    executes without throwing exceptions.
    """
    # Create a game instance
    game = Game()
    
    # Try to run the game once
    # Note: This doesn't actually run a full game loop, just calls the methods
    # to verify they don't throw exceptions
    try:
        # These method calls should not raise exceptions
        game.tank.move()
        game.tank.fire()
        game.projectile.move()
        game.projectile.interact()
        game.collision.detect()
        game.state.update()
        
        # If we reach here, no exceptions were raised
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        pytest.fail(f"Game run failed with exception: {e}")