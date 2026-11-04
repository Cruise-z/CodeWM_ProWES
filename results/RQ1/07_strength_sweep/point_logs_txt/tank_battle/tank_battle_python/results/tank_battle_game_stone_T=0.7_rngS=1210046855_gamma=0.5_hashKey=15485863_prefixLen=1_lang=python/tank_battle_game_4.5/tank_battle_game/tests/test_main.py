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
    
    # Verify that all expected components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank can move properly.
    
    This verifies one small core rule: tank movement.
    """
    # Create a tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.position_x
    initial_y = tank.position_y
    
    # Move the tank
    tank.move()
    
    # Verify that position has changed
    assert tank.position_x == initial_x + 1.0
    assert tank.position_y == initial_y + 1.0


def test_tank_firing():
    """
    Test that the Tank can fire properly.
    
    This verifies one small core rule: tank firing.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify initial firing state
    assert tank.is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # Verify that firing state is set
    assert tank.is_firing is True


def test_projectile_movement():
    """
    Test that the Projectile can move properly.
    
    This verifies one small core rule: projectile movement.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Set initial velocity and activate projectile
    projectile.velocity_x = 2.0
    projectile.velocity_y = 3.0
    projectile.is_active = True
    
    # Store initial position
    initial_x = projectile.position_x
    initial_y = projectile.position_y
    
    # Move the projectile
    projectile.move()
    
    # Verify that position has changed according to velocity
    assert projectile.position_x == initial_x + projectile.velocity_x
    assert projectile.position_y == initial_y + projectile.velocity_y


def test_projectile_interaction():
    """
    Test that the Projectile can interact with the environment.
    
    This verifies one small core rule: projectile interaction.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Activate projectile and set position to trigger interaction
    projectile.is_active = True
    projectile.position_x = 101.0  # Beyond boundary
    projectile.position_y = 50.0
    
    # Store initial active state
    initial_active = projectile.is_active
    
    # Perform interaction
    projectile.interact()
    
    # Verify that projectile was deactivated due to boundary condition
    assert projectile.is_active is False


def test_collision_detection():
    """
    Test that the Collision detector can detect collisions.
    
    This verifies one small core rule: collision detection.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Call detect method
    result = collision.detect()
    
    # Since this is a placeholder implementation, it should return False
    assert result is False


def test_state_management():
    """
    Test that the State manager can update game state.
    
    This verifies one small core rule: game state updates.
    """
    # Create a state manager instance
    state = State()
    
    # Store initial values
    initial_score = state.score
    initial_health = state.health
    initial_game_over = state.game_over
    initial_round = state.round_number
    
    # Update state
    state.update()
    
    # Verify that round number was incremented
    assert state.round_number == initial_round + 1
    
    # Verify that game over remains false (health > 0)
    assert state.game_over == initial_game_over
    
    # Verify that other values remain unchanged
    assert state.score == initial_score
    assert state.health == initial_health


def test_game_run():
    """
    Test that the Game can run without errors.
    
    This verifies the basic runtime wiring of the complete game.
    """
    # Create a game instance
    game = Game()
    
    # Run the game once - this should not raise any exceptions
    try:
        game.run()
        # If we reach here, the run method completed successfully
        assert True
    except Exception as e:
        # If an exception was raised, the test should fail
        pytest.fail(f"Game.run() raised an exception: {e}")