"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Any, Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization() -> None:
    """
    Test that the Game class can be initialized correctly.
    """
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that the game components are properly initialized
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement() -> None:
    """
    Test that the Snake class can move correctly.
    """
    # Create a snake at initial position (10, 10)
    snake = Snake((10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert snake.body == [(10, 10)]
    
    # Move the snake
    snake.move()
    
    # After one move, head should be at (11, 10) since default direction is right
    assert snake.head == (11, 10)
    assert snake.body == [(11, 10), (10, 10)]


def test_snake_growth() -> None:
    """
    Test that the Snake class can grow correctly.
    """
    # Create a snake at initial position (10, 10)
    snake = Snake((10, 10))
    
    # Grow the snake
    snake.grow()
    
    # Move the snake - this should now add a new segment
    snake.move()
    
    # Head should be at (11, 10)
    assert snake.head == (11, 10)
    # Body should have 3 segments due to growth
    assert len(snake.body) == 3
    assert snake.body == [(11, 10), (10, 10), (10, 10)]


def test_food_generation() -> None:
    """
    Test that the Food class can generate food at random positions.
    """
    # Create food with a small grid
    food = Food((5, 5))
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 5
    assert 0 <= pos[1] < 5
    
    # Generate new food
    old_pos = food.position
    food.generate_food()
    
    # New position should be different (very likely) and within bounds
    new_pos = food.position
    assert 0 <= new_pos[0] < 5
    assert 0 <= new_pos[1] < 5
    # Note: Positions could theoretically be the same, but very unlikely


def test_collision_detection() -> None:
    """
    Test that the Collision class can detect collisions correctly.
    """
    collision = Collision()
    
    # Test collision with empty list
    assert collision.check_collision((0, 0), []) is False
    
    # Test collision with matching position
    assert collision.check_collision((1, 1), [(0, 0), (1, 1), (2, 2)]) is True
    
    # Test no collision with non-matching position
    assert collision.check_collision((1, 1), [(0, 0), (2, 2), (3, 3)]) is False


def test_game_run_with_mocked_pygame() -> None:
    """
    Test that the game can run with mocked pygame to avoid display dependencies.
    """
    # Mock pygame functions to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.set_caption'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Mock events to simulate game exit
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create and run game
        game = Game()
        result = game.run_game()
        
        # Verify result
        assert result == "Game ended successfully"


def test_snake_direction_change() -> None:
    """
    Test that the Snake class can change direction correctly.
    """
    snake = Snake((10, 10))
    
    # Initial direction should be right
    assert snake._direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))  # This would reverse direction
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_snake_collision_with_self() -> None:
    """
    Test that the Snake class can detect collisions with itself.
    """
    snake = Snake((10, 10))
    
    # Move snake to create a body
    snake.move()
    snake.move()
    
    # Create a collision checker
    collision = Collision()
    
    # Check if head collides with body (it shouldn't yet)
    assert collision.check_collision(snake.head, snake.body[1:]) is False
    
    # Move again to make head collide with body
    snake.move()
    
    # Now head should collide with body
    assert collision.check_collision(snake.head, snake.body[1:]) is True


def test_food_position_bounds() -> None:
    """
    Test that food positions are always within grid bounds.
    """
    # Create food with a 3x3 grid
    food = Food((3, 3))
    
    # Generate multiple foods and check they're all within bounds
    for _ in range(100):
        food.generate_food()
        pos = food.position
        assert 0 <= pos[0] < 3
        assert 0 <= pos[1] < 3


def test_snake_body_property() -> None:
    """
    Test that the Snake's body property returns a copy, not reference.
    """
    snake = Snake((5, 5))
    
    # Get body and modify it
    body = snake.body
    body.append((100, 100))
    
    # Original snake body should not be affected
    assert (100, 100) not in snake.body


if __name__ == "__main__":
    # Run all tests
    test_game_initialization()
    test_snake_movement()
    test_snake_growth()
    test_food_generation()
    test_collision_detection()
    test_game_run_with_mocked_pygame()
    test_snake_direction_change()
    test_snake_collision_with_self()
    test_food_position_bounds()
    test_snake_body_property()
    print("All tests passed!")