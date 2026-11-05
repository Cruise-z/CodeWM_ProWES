"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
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
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire."""
    tank = Tank()
    
    # Fire the tank and verify result
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_projectile_interaction():
    """Test that the Projectile class can interact."""
    projectile = Projectile()
    
    # Interact with environment and verify result
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test collision detection with overlapping boxes
    tank_pos = (0.0, 0.0)
    proj_pos = (0.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test collision detection with non-overlapping boxes
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_game_state_update():
    """Test that the State class can update game state."""
    state = State(score=0, round_number=1, game_over=False)
    
    # Update state with hit_target action
    state.update(action="hit_target")
    assert state.score == 10
    
    # Update state with new_round action
    state.update(action="new_round")
    assert state.round_number == 2
    
    # Update state with game_over action
    state.update(action="game_over")
    assert state.game_over is True
    
    # Get current state
    current_state = state.get_state()
    assert "score" in current_state
    assert "round_number" in current_state
    assert "game_over" in current_state


def test_game_run_method():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_runtime_wiring():
    """Test basic runtime wiring by ensuring all modules can be imported and used together."""
    # Import all modules to ensure they can be imported
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances are created correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Test that they work together in the expected way
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Test that the game can run (this is a simple test of integration)
    # We're not testing the full game loop here, just that it doesn't crash
    try:
        game.run()
        assert True
    except Exception as e:
        pytest.fail(f"Integration test failed: {e}")