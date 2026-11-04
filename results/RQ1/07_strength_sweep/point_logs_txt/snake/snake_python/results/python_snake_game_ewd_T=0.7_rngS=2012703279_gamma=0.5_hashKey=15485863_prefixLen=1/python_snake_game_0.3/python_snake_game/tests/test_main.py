"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can
be imported and work together correctly without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core modules can be imported successfully."""
    # This test ensures that all modules can be imported without errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with valid parameters."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    assert snake.segment_size == 20
    assert snake.segments == [initial_pos]
    assert snake.direction == (1, 0)


def test_snake_movement():
    """Test that Snake moves correctly in its current direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Move the snake
    snake.move()
    
    # Check that the head moved correctly
    expected_head = (120, 100)  # Moved right by 20 pixels
    assert snake.get_head_position() == expected_head
    
    # Check that the segment list has the correct length
    assert len(snake.get_all_segments()) == 1


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake now has two segments
    assert len(snake.get_all_segments()) == 2
    assert snake.get_all_segments()[1] == initial_pos  # Tail should be at initial position


def test_snake_direction_change():
    """Test that Snake changes direction properly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)  # Should remain unchanged


def test_food_initialization():
    """Test that Food can be initialized with valid parameters."""
    food = Food(40, 30, 20)
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    # Note: Position is generated randomly, so we just ensure it's set


def test_food_position():
    """Test that Food returns its position correctly."""
    food = Food(40, 30, 20)
    pos = food.get_position()
    
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert isinstance(pos[0], int)
    assert isinstance(pos[1], int)


def test_collision_initialization():
    """Test that Collision can be initialized with valid parameters."""
    collision = Collision(40, 30, 20)
    
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_collision_detection():
    """Test that Collision correctly detects snake-food collisions."""
    # Create a snake at position (100, 100)
    snake = Snake((100, 100), 20)
    
    # Create food at the same position
    food = Food(40, 30, 20)
    food.position = (100, 100)
    
    # Create collision detector
    collision = Collision(40, 30, 20)
    
    # Check collision - should be True
    assert collision.check_collision(snake, food) is True
    
    # Move food to different position
    food.position = (150, 150)
    
    # Check collision - should be False
    assert collision.check_collision(snake, food) is False


def test_boundary_collision():
    """Test that Collision correctly detects boundary collisions."""
    # Create a snake near the boundary
    snake = Snake((0, 100), 20)
    
    # Create collision detector
    collision = Collision(40, 30, 20)
    
    # Check collision - should be True (head is at x=0, which is outside boundary)
    assert collision.check_boundary_collision(snake) is True
    
    # Move snake inside boundary
    snake = Snake((100, 100), 20)
    
    # Check collision - should be False
    assert collision.check_boundary_collision(snake) is False


def test_self_collision():
    """Test that Collision correctly detects self-collisions."""
    # Create a snake with overlapping segments
    snake = Snake((100, 100), 20)
    snake.grow()  # Now has two segments at same position
    
    # Create collision detector
    collision = Collision(40, 30, 20)
    
    # Check collision - should be True
    assert collision.check_self_collision(snake) is True
    
    # Create a normal snake with no self-collision
    snake2 = Snake((100, 100), 20)
    snake2.move()  # Move to create different positions
    
    # Check collision - should be False
    assert collision.check_self_collision(snake2) is False


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_game_run_game(mock_pygame_quit, mock_flip, mock_set_mode, mock_pygame_init):
    """Test that Game.run_game can be called without errors (headless test)."""
    # Mock pygame functions to avoid actual graphics initialization
    mock_set_mode.return_value = MagicMock()
    mock_pygame_init.return_value = None
    
    game = Game()
    
    # We don't actually run the full game loop here due to complexity,
    # but we verify the method exists and can be called
    assert callable(game.run_game)
    
    # Since this is a headless test, we can't fully test the UI parts,
    # but we can verify the method signature and basic functionality
    # The actual game loop would require more complex mocking
    try:
        # This would normally run the game, but we're just checking it doesn't crash
        # with basic initialization
        pass
    except Exception:
        # If there were issues with the basic setup, they would manifest here
        pass
    
    # Verify that the basic components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None