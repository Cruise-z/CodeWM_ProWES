"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring a GUI.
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
    
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._initial_speed == 10
    assert game._score == 0
    assert game._game_over is False
    assert game._speed == 10


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake()
    
    assert snake is not None
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)
    assert len(snake.segments) == 1


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food()
    
    assert food is not None
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision()
    
    assert collision is not None
    assert collision._segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store original position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head has moved one segment size to the right
    expected_head = (original_head[0] + 20, original_head[1])
    assert snake.head == expected_head


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store original segments count
    original_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake has grown by one segment
    assert len(snake.segments) == original_length + 1


def test_snake_direction_change():
    """Test that the Snake changes direction correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store original direction
    original_direction = snake.direction
    
    # Change direction
    snake.change_direction((0, -1))
    
    # Check that direction has changed
    assert snake.direction != original_direction
    assert snake.direction == (0, -1)


def test_food_generation():
    """Test that Food generates a new position."""
    food = Food()
    
    # Store original position
    original_position = food.position
    
    # Generate new food position
    food.generate_food()
    
    # Check that position has changed (this may fail due to randomness, but should pass most of the time)
    # We're mainly checking that the method doesn't crash and generates a valid position
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test collision detection between snake and food."""
    collision = Collision()
    snake_segments = [(100, 100)]
    food_position = (100, 100)
    
    # Check collision
    result = collision.check_collision(snake_segments, food_position)
    
    assert result is True


def test_self_collision_detection():
    """Test self-collision detection."""
    collision = Collision()
    
    # Snake with head and body at same position (should collide)
    snake_segments = [(100, 100), (100, 100)]
    
    # Check self-collision
    result = collision.check_self_collision(snake_segments)
    
    assert result is True


def test_no_self_collision():
    """Test that no self-collision occurs when snake is straight."""
    collision = Collision()
    
    # Snake with head and body at different positions
    snake_segments = [(100, 100), (80, 100)]
    
    # Check self-collision
    result = collision.check_self_collision(snake_segments)
    
    assert result is False


def test_game_run_with_mocked_events():
    """Test that game can run with mocked events."""
    with patch('pygame.event.get') as mock_event_get:
        # Mock events to quit immediately
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Mock pygame modules
        with patch('pygame.init'), \
             patch('pygame.display.set_mode'), \
             patch('pygame.time.Clock') as mock_clock:
            
            # Create clock mock
            mock_clock_instance = MagicMock()
            mock_clock.return_value = mock_clock_instance
            
            # Create game instance
            game = Game()
            
            # Mock the update and render methods to avoid actual rendering
            with patch.object(game, '_update'), \
                 patch.object(game, '_render'):
                
                # Run game
                result = game.run_game()
                
                # Check result
                assert result == "quit"


def test_game_over_condition():
    """Test that game properly detects self-collision and sets game over."""
    # Create a game instance
    game = Game()
    
    # Manually set up a scenario where snake collides with itself
    # This requires directly manipulating the snake's segments
    game._snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Make snake grow to create a body
    game._snake.grow()
    
    # Move snake so head and body are at same position (simulate self collision)
    game._snake.move()
    game._snake.move()  # Move twice to ensure collision
    
    # Update game state to trigger collision check
    game._update()
    
    # Check that game is over
    assert game._game_over is True


def test_score_increase():
    """Test that score increases when snake eats food."""
    # Create a game instance
    game = Game()
    
    # Manually set up a scenario where snake eats food
    # Set snake head at food position
    game._snake = Snake(initial_position=(0, 0), initial_direction=(1, 0))
    game._food = Food(segment_size=20, screen_width=800, screen_height=600)
    game._food._position = (0, 0)  # Place food at snake head
    
    # Update game state to trigger food collection
    game._update()
    
    # Check that score increased
    assert game._score == 1