"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main modules without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 3)
    
    assert snake is not None
    assert snake.head == initial_pos
    assert len(snake.body) == 3
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(800, 600, 20)
    
    assert food is not None
    assert hasattr(food, '_screen_width')
    assert hasattr(food, '_screen_height')
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_position')


def test_collision_wall_detection():
    """Test wall collision detection logic."""
    # Test collision with left wall
    assert Collision.check_collision_with_walls((0, 100), 800, 600, 20) == True
    
    # Test collision with top wall
    assert Collision.check_collision_with_walls((100, 0), 800, 600, 20) == True
    
    # Test collision with right wall
    assert Collision.check_collision_with_walls((800, 100), 800, 600, 20) == True
    
    # Test collision with bottom wall
    assert Collision.check_collision_with_walls((100, 600), 800, 600, 20) == True
    
    # Test no collision
    assert Collision.check_collision_with_walls((100, 100), 800, 600, 20) == False


def test_collision_food_detection():
    """Test food collision detection logic."""
    snake_head = (100, 100)
    food_position = (100, 100)
    
    assert Collision.check_collision_with_food(snake_head, food_position) == True
    
    food_position = (120, 100)
    assert Collision.check_collision_with_food(snake_head, food_position) == False


def test_collision_self_detection():
    """Test self collision detection logic."""
    # Test empty snake (should not collide)
    assert Collision.check_collision_with_self([]) == False
    
    # Test snake with less than 2 segments
    body = [(100, 100)]
    assert Collision.check_collision_with_self(body) == False
    
    # Test snake with no self collision
    body = [(100, 100), (120, 100), (140, 100)]
    assert Collision.check_collision_with_self(body) == False
    
    # Test snake with self collision
    body = [(100, 100), (120, 100), (100, 100)]
    assert Collision.check_collision_with_self(body) == True


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake((100, 100), 3)
    
    # Save initial state
    initial_body = snake.body[:]
    
    # Move the snake
    snake.move()
    
    # Check that head moved in the current direction (right)
    expected_head = (120, 100)
    assert snake.head == expected_head
    
    # Check that the body shifted properly
    assert len(snake.body) == 3
    assert snake.body[0] == expected_head  # Head moved
    assert snake.body[1] == initial_body[0]  # Second segment became head
    assert snake.body[2] == initial_body[1]  # Third segment became second


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake((100, 100), 3)
    
    # Save initial state
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake grew by one segment
    assert len(snake.body) == initial_length + 1
    assert snake.body[-1] == snake.body[-2]  # Last segment duplicates the previous tail


def test_snake_direction_change():
    """Test snake direction changing logic."""
    snake = Snake((100, 100), 3)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Change direction to down
    snake.change_direction((0, 1))
    assert snake._direction == (0, 1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, -1))  # This would reverse the current direction
    assert snake._direction == (0, 1)  # Should remain unchanged


def test_food_generation():
    """Test food generation logic."""
    food = Food(800, 600, 20)
    snake_body = [(100, 100), (120, 100), (140, 100)]
    
    # Generate food
    food.generate_food(snake_body)
    
    # Check that food was generated
    assert food.position is not None
    
    # Check that food doesn't collide with snake (very unlikely but possible due to randomness)
    assert food.position not in snake_body


def test_headless_game_run():
    """Test that the game can run without graphics (headless)."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.display.set_mode') as mock_set_mode:
        mock_set_mode.return_value = None
        
        # Mock pygame.time.Clock to avoid timing issues
        with patch('pygame.time.Clock') as mock_clock:
            mock_clock_instance = mock_clock.return_value
            mock_clock_instance.tick.return_value = None
            
            # Mock pygame.event.get to avoid event handling
            with patch('pygame.event.get') as mock_event_get:
                mock_event_get.return_value = [
                    pygame.event.Event(pygame.QUIT),
                ]
                
                # Mock pygame.display.flip to avoid actual display updates
                with patch('pygame.display.flip') as mock_flip:
                    # Mock pygame.font.Font to avoid font initialization
                    with patch('pygame.font.Font') as mock_font:
                        mock_font.return_value = None
                        
                        # Create a minimal game instance
                        game = Game(800, 600, 20)
                        
                        # Try to run the game briefly
                        result = game.run_game()
                        
                        # Should return "ended" when quit event is processed
                        assert result == "ended"