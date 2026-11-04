"""Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works and validates one small core rule
from the game logic.
"""

import sys
from unittest.mock import Mock, patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that Game can be initialized with default components."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_initialization_with_custom_components():
    """Test that Game can be initialized with custom components."""
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    assert game._tank is mock_tank
    assert game._projectile is mock_projectile
    assert game._collision is mock_collision
    assert game._state is mock_state


def test_game_run_method_calls_expected_functions():
    """Test that Game.run() calls the expected methods on its components."""
    # Create mocks for all components
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    # Create game with mocks
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    # Call run method
    game.run()
    
    # Verify that each component's methods were called
    mock_tank.move.assert_called_once()
    mock_tank.fire.assert_called_once()
    mock_projectile.move.assert_called_once()
    mock_projectile.interact.assert_called_once()
    mock_collision.detect.assert_called_once()
    mock_state.update.assert_called_once()


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position (should collide)
    projectile = Projectile(position=(0.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, [projectile])
    
    # Should detect collision since they're at the same position
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at a different position (should not collide)
    projectile = Projectile(position=(2.0, 2.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, [projectile])
    
    # Should not detect collision since distance > 1.0
    assert result is False


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["is_game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state
    state.set_state({"score": 100, "round": 2})
    
    # Get updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["round"] == 2
    assert updated_state["is_game_over"] is False
    assert updated_state["winner"] is None


def test_main_function_runs_without_exception():
    """Test that the main function runs without throwing exceptions."""
    # Patch sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Import main function
        from Main import main
        
        # Call main function
        exit_code = main()
        
        # Verify that sys.exit was called with 0 (success)
        mock_exit.assert_called_once_with(0)
        
        # Verify main returned 0
        assert exit_code == 0


def test_main_function_handles_exception():
    """Test that main function handles exceptions correctly."""
    # Patch the Game.run method to raise an exception
    with patch('tank_battle_game.game.Game.run') as mock_run:
        mock_run.side_effect = Exception("Test exception")
        
        # Patch sys.exit to prevent actual exit during testing
        with patch('sys.exit') as mock_exit:
            # Import main function
            from Main import main
            
            # Call main function
            exit_code = main()
            
            # Verify that sys.exit was called with 1 (failure)
            mock_exit.assert_called_once_with(1)
            
            # Verify main returned 1
            assert exit_code == 1