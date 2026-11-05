"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.fps == 10
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running == False
    assert game.score == 0


def test_snake_movement():
    """Test that the Snake moves correctly in different directions."""
    # Test initial position
    snake = Snake((100, 100), 20)
    assert snake.get_head_position() == (100, 100)
    
    # Test moving right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.get_head_position() == (120, 100)
    
    # Test moving down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.get_head_position() == (120, 120)
    
    # Test moving left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.get_head_position() == (100, 120)
    
    # Test moving up
    snake.change_direction("UP")
    snake.move()
    assert snake.get_head_position() == (100, 100)


def test_food_generation():
    """Test that Food generates positions within valid bounds."""
    food = Food(800, 600, 20)
    
    # Generate multiple foods and verify they're within bounds
    for _ in range(100):
        food.generate_food()
        pos = food.get_position()
        x, y = pos
        
        # Check bounds
        assert 0 <= x <= 780
        assert 0 <= y <= 580
        
        # Check grid alignment
        assert x % 20 == 0
        assert y % 20 == 0


def test_collision_detection():
    """Test collision detection between snake and food."""
    # Create snake at food position
    snake = Snake((100, 100), 20)
    food = Food(800, 600, 20)
    food.position = (100, 100)  # Place food at snake head
    
    # Check collision
    assert Collision.check_snake_food_collision(snake, food) == True
    
    # Move snake away
    snake.move()
    assert Collision.check_snake_food_collision(snake, food) == False


def test_boundary_collision():
    """Test that boundary collision is detected correctly."""
    # Create snake at boundary
    snake = Snake((0, 100), 20)
    food = Food(800, 600, 20)
    
    # Check collision with left boundary
    assert Collision.check_snake_boundary_collision(snake, 800, 600, 20) == True
    
    # Move snake inside bounds
    snake = Snake((100, 100), 20)
    assert Collision.check_snake_boundary_collision(snake, 800, 600, 20) == False


def test_self_collision():
    """Test that self collision is detected correctly."""
    # Create snake that will collide with itself
    snake = Snake((100, 100), 20)
    snake.change_direction("RIGHT")
    snake.move()  # Now head is at (120, 100)
    snake.change_direction("DOWN")
    snake.move()  # Now head is at (120, 120)
    snake.change_direction("LEFT")
    snake.move()  # Now head is at (100, 120)
    snake.change_direction("UP")
    snake.move()  # Now head is back at (100, 100), collision!
    
    # Check self collision
    assert Collision.check_snake_self_collision(snake) == True


def test_game_run_method_returns_string():
    """Test that game run method returns correct string values."""
    with patch('pygame.init'), patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), patch('pygame.event.get') as mock_event_get:
        
        # Mock events to immediately quit
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Mock display update methods to avoid actual rendering
        with patch('pygame.display.flip'):
            game = Game()
            
            # Run the game and check return value
            result = game.run_game()
            assert isinstance(result, str)
            assert result in ["quit", "game_over"]


def test_runtime_wiring():
    """Test that all modules are properly wired together at runtime."""
    # Ensure all imports work
    from python_snake_game import Game, Snake, Food, Collision
    
    # Ensure the main modules can be instantiated
    game = Game()
    snake = Snake()
    food = Food(800, 600)
    collision = Collision()
    
    # Verify basic functionality
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)