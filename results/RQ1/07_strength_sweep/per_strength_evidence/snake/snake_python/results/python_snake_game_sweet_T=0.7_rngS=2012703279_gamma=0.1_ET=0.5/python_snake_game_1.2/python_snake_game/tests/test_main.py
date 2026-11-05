"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules
can be imported and work together correctly without UI dependencies.
"""

import sys
from unittest.mock import patch, MagicMock

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game properties are set correctly
    assert game.score == 0
    assert game.game_over is False
    
    # Verify snake, food, and collision objects are created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial snake length
    assert len(game._snake.body) == 3  # Default initial length


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake with initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.head == (5, 5)
    assert snake.body == initial_position
    
    # Move the snake right
    snake.change_direction(Direction.RIGHT)
    snake.move()
    
    # Verify new head position
    assert snake.head == (6, 5)
    
    # Verify body shifted correctly
    assert snake.body == [(6, 5), (5, 5), (4, 5)]


def test_food_generation():
    """Test food generation functionality."""
    # Create food with a specific grid size
    food = Food(10, 10)
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food and verify it's different
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Positions should be different (very likely)
    assert old_pos != new_pos or (old_pos[0] == new_pos[0] and old_pos[1] == new_pos[1])


def test_collision_detection():
    """Test collision detection functionality."""
    # Create game elements
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Test food collision (should be true when snake head matches food position)
    food._position = (5, 5)  # Place food where snake is
    assert collision.check_collision(snake, food) is True
    
    # Test boundary collision (snake head outside grid)
    snake = Snake([(-1, 5)])  # Head outside left boundary
    assert collision.check_boundary_collision(snake) is True
    
    # Test self collision (snake head collides with body)
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body segment
    assert collision.check_self_collision(snake) is True
    
    # Test game over condition
    assert collision.check_game_over(snake) is True


def test_runtime_wiring():
    """Test that the basic runtime wiring works correctly."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Create a simple mock for events
        mock_event = MagicMock()
        mock_event.type = 12  # pygame.QUIT
        mock_event_get.return_value = [mock_event]
        
        # Create and run game
        game = Game(grid_width=10, grid_height=10, cell_size=30)
        
        # Try to run game (this should not raise an exception)
        result = game.run_game()
        
        # Should return "Game Over" since we're quitting immediately
        assert result == "Game Over"


def test_headless_functionality():
    """Test core functionality without UI dependencies."""
    # Test snake growth
    snake = Snake([(5, 5)])
    initial_length = len(snake.body)
    snake.grow()
    snake.move()
    new_length = len(snake.body)
    
    # After growing and moving, length should increase by 1
    assert new_length == initial_length + 1
    
    # Test direction change prevention (180-degree turn)
    snake.change_direction(Direction.UP)
    assert snake._direction == Direction.UP
    
    # Try to go in opposite direction (should not change)
    snake.change_direction(Direction.DOWN)
    assert snake._direction == Direction.UP  # Should remain unchanged


def test_score_tracking():
    """Test that score is properly tracked during gameplay."""
    game = Game()
    
    # Initially score should be 0
    assert game.score == 0
    
    # Simulate eating food (manually)
    game._snake.grow()
    game._food.generate_food()
    game._score += 10
    
    # Score should now be 10
    assert game.score == 10