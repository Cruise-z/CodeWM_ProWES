"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as required by the task specification.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    This ensures the main modules can be imported and instantiated.
    """
    # Test that we can import and instantiate all core components
    game = Game()
    assert isinstance(game, Game)
    
    snake = Snake()
    assert isinstance(snake, Snake)
    
    food = Food()
    assert isinstance(food, Food)
    
    collision = Collision()
    assert isinstance(collision, Collision)


def test_core_rule_snake_movement():
    """
    Test one small core rule: snake movement logic.
    """
    # Create a snake with initial position
    initial_position = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_position)
    
    # Verify initial position
    assert snake.segments == initial_position
    assert snake.head == (5, 10)
    
    # Move snake right
    snake.move((1, 0))
    
    # Verify new position
    expected_position = [(6, 10), (5, 10), (4, 10)]
    assert snake.segments == expected_position
    assert snake.head == (6, 10)
    
    # Move snake down
    snake.move((0, 1))
    
    # Verify new position
    expected_position = [(6, 11), (6, 10), (5, 10)]
    assert snake.segments == expected_position
    assert snake.head == (6, 11)


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation logic.
    """
    # Create food with specific grid size
    food = Food(grid_width=10, grid_height=10)
    
    # Generate food and verify it's within bounds
    food.generate_food()
    pos = food.position
    
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate multiple foods and verify they're different
    positions = set()
    for _ in range(100):
        food.generate_food()
        positions.add(food.position)
    
    # Should have generated multiple unique positions
    assert len(positions) > 1


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection logic.
    """
    # Create snake and food
    snake = Snake([(5, 5)])
    food = Food()
    food._position = (5, 5)  # Set food position to match snake head
    
    # Create collision detector
    collision = Collision(grid_width=10, grid_height=10)
    
    # Check if food is eaten
    assert food.check_eaten(snake.head) is True
    
    # Check collision with food
    snake_collided, boundary_collided = collision.check_collision(snake, food)
    assert snake_collided is True
    assert boundary_collided is False
    
    # Check self collision (snake collides with itself)
    snake_self_collision = Snake([(5, 5), (5, 5)])  # Two segments at same position
    collision_self = Collision()
    snake_collided_self, boundary_collided_self = collision_self.check_collision(
        snake_self_collision, food
    )
    assert snake_collided_self is True
    assert boundary_collided_self is False


def test_game_initialization():
    """
    Test that the game initializes correctly.
    """
    game = Game(grid_width=15, grid_height=10)
    
    assert game._grid_width == 15
    assert game._grid_height == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.key.get_pressed')
def test_game_run(mock_key_get, mock_event_get, mock_clock, mock_flip, 
                  mock_display_mode, mock_pygame_init):
    """
    Test the game run method with mocked pygame calls.
    """
    # Setup mocks
    mock_pygame_init.return_value = None
    mock_display_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
    mock_key_get.return_value = MagicMock()
    
    # Create game
    game = Game()
    
    # Mock the drawing methods to avoid actual rendering
    with patch.object(game, '_draw_game') as mock_draw:
        # Run game - this should end immediately due to QUIT event
        result = game.run_game()
        
        # Verify result
        assert result == "Game completed successfully"
        
        # Verify that drawing was called
        mock_draw.assert_called()


if __name__ == "__main__":
    # Run the tests if this file is executed directly
    pytest.main([__file__, "-v"])