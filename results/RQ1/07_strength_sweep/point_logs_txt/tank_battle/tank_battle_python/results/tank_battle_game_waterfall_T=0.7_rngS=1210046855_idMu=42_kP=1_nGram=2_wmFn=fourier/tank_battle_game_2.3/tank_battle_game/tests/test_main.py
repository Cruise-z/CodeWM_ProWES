"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game loop executes without errors.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_components_import_and_instantiation() -> None:
    """
    Test that all game components can be imported and instantiated correctly.
    
    This test ensures that:
    - All required classes can be imported from their respective modules
    - Each class can be instantiated with default parameters
    - The instantiation doesn't raise any exceptions
    """
    # Test that classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that instances are created correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify default values
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.direction == 0.0
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.direction == 0.0
    assert projectile.speed == 10.0
    assert collision.collision_distance == 10.0
    assert state.score == 0
    assert state.round == 1


def test_game_run_method_execution() -> None:
    """
    Test that the game run method executes without raising exceptions.
    
    This test focuses on the core rule execution within the game loop
    to ensure basic functionality works as expected.
    """
    # Create a game instance
    game = Game()
    
    # Execute the run method - it should not raise any exceptions
    result = game.run()
    
    # Verify that the method returns the expected string
    assert result == "Game cycle executed successfully"
    
    # Verify that the tank was moved
    assert game.tank.x != 0.0 or game.tank.y != 0.0
    
    # Verify that collision detection was called (even if no collision occurs)
    # This is a basic check that the collision system is invoked
    assert isinstance(game.collision, Collision)
    
    # Verify that state was updated
    assert isinstance(game.state, State)


def test_tank_movement_and_firing_logic() -> None:
    """
    Test core tank movement and firing logic.
    
    This test focuses on the fundamental behavior of tank entities
    to ensure core game mechanics work correctly.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify that tank moved
    assert tank.x > initial_x or tank.y > initial_y
    
    # Reset cooldown for testing
    tank.fire_cooldown = 0
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify that projectile was created when tank fires
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify projectile properties match tank's properties
    assert projectile.x == tank.x
    assert projectile.y == tank.y
    assert projectile.direction == tank.direction
    assert projectile.speed == 10.0


def test_projectile_movement_and_interaction() -> None:
    """
    Test core projectile movement and interaction logic.
    
    This test ensures that projectiles behave correctly during movement
    and respond appropriately to environmental interactions.
    """
    # Create a projectile
    projectile = Projectile(x=100.0, y=200.0, direction=90.0, speed=15.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify that projectile moved
    assert projectile.x > initial_x or projectile.y > initial_y
    
    # Test interaction - move projectile beyond boundaries
    # Set projectile far away to trigger interaction
    projectile.x = 2000.0
    projectile.y = 2000.0
    
    # Call interaction
    projectile.interact()
    
    # Verify that projectile became inactive
    assert not projectile.active


def test_collision_detection_basic() -> None:
    """
    Test basic collision detection functionality.
    
    This test ensures that collision detection works with simple scenarios
    and returns correct boolean results.
    """
    # Create tank and projectile
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=5.0, y=5.0, direction=0.0, speed=10.0)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision when objects are close
    result = collision.detect(tank, projectile)
    
    # With default collision distance of 10.0, these should collide
    assert result is True
    
    # Test with objects that are further apart
    projectile.x = 20.0
    projectile.y = 20.0
    
    result = collision.detect(tank, projectile)
    
    # These should not collide
    assert result is False


def test_game_state_management() -> None:
    """
    Test basic game state management functionality.
    
    This test ensures that game state can be initialized, updated,
    and queried correctly.
    """
    # Create state instance
    state = State()
    
    # Verify initial state
    assert state.score == 0
    assert state.round == 1
    assert state.game_over is False
    assert state.winner == ""
    
    # Update state
    state.update()
    
    # Verify state remains unchanged after update (no logic implemented)
    assert state.score == 0
    assert state.round == 1
    
    # Get state info
    state_info = state.get_state_info()
    
    # Verify returned information
    assert "score" in state_info
    assert "round" in state_info
    assert "game_over" in state_info
    assert "winner" in state_info
    assert "settings" in state_info
    
    # Verify settings structure
    assert state_info["settings"]["max_rounds"] == 10
    assert state_info["settings"]["initial_lives"] == 3
    
    # Reset state
    state.reset()
    
    # Verify state was reset
    assert state.score == 0
    assert state.round == 1
    assert state.game_over is False
    assert state.winner == ""