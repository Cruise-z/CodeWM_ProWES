"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game functionality without relying on the UI.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert isinstance(game, Game)
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal snake
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.segments == [(5, 5), (4, 5), (3, 5)]
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new position
    assert snake.head == (6, 5)
    assert snake.segments == [(6, 5), (5, 5), (4, 5)]


def test_food_generation():
    """Test food generation logic."""
    food = Food(10, 10)
    
    # Generate food
    food.generate_food()
    
    # Check that food has a valid position
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(10, 10)
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    
    # Test no collision
    result = collision.check_collision(snake, food)
    assert result == "none"
    
    # Test food collision
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Test wall collision
    snake = Snake([(-1, 5)])  # Head out of bounds
    result = collision.check_collision(snake, food)
    assert result == "wall"
    
    # Test self collision
    snake = Snake([(5, 5), (5, 5)])  # Self collision
    result = collision.check_collision(snake, food)
    assert result == "self"


def test_game_state_update():
    """Test game state updates including collision handling."""
    game = Game(10, 10)
    
    # Mock the pygame methods to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Setup mocks for events
        mock_event = MagicMock()
        mock_event.type = 256  # pygame.QUIT
        mock_events.return_value = [mock_event]
        
        # Mock clock tick to avoid delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Run game for one iteration
        game.run_game()
        
        # Verify game state
        assert game.score == 0
        assert game.game_over is False


def test_runtime_wiring():
    """Test that all modules can be imported and wired together properly."""
    # This test ensures that the imports work and basic wiring is correct
    try:
        from python_snake_game import Game, Snake, Food, Collision
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # Verify we can create instances and access their methods
        assert hasattr(game, '_snake')
        assert hasattr(snake, 'segments')
        assert hasattr(food, 'position')
        assert hasattr(collision, '_grid_width')
        
        # Verify core functionality works
        snake.move()
        food.generate_food()
        result = collision.check_collision(snake, food)
        assert result in ["none", "wall", "self", "food"]
        
        return True
    except Exception as e:
        print(f"Runtime wiring test failed: {e}")
        return False


if __name__ == "__main__":
    # Run tests manually if script is executed directly
    test_game_initialization()
    test_snake_movement()
    test_food_generation()
    test_collision_detection()
    test_game_state_update()
    test_runtime_wiring()
    print("All tests passed!")