"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between game entities like Snake, Food, and Collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_snake_position: Initial position of the snake's head
        """
        # Game window setup
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize game entities
        self._snake = Snake(initial_snake_position, segment_size)
        self._food = Food(grid_width, grid_height, segment_size)
        self._collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Setup pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ('win' or 'lose')
        """
        # Initialize pygame
        pygame.init()
        
        try:
            # Main game loop
            running = True
            while running and not self._game_over:
                # Handle events
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        running = False
                    elif event.type == pygame.KEYDOWN:
                        self._handle_keydown(event.key)
                
                # Update game state
                self._update()
                
                # Render the game
                self._render()
                
                # Control game speed
                self._clock.tick(10)  # 10 FPS
                
            # Return game result
            return "lose" if self._game_over else "win"
            
        except Exception as e:
            raise RuntimeError(f"Error during game execution: {e}")
        finally:
            # Clean up pygame resources
            pygame.quit()
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Get snake head position
        head_pos = self._snake.get_head_position()
        
        # Check for collisions
        if self._collision.check_collision_with_self(self._snake.get_segments()):
            self._game_over = True
            return
            
        if self._collision.check_collision_with_boundary(head_pos):
            self._game_over = True
            return
            
        # Check if food was collected
        if self._collision.check_food_collection(
            head_pos, 
            self._food.get_position()
        ):
            # Grow snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.get_segments())
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Update display
        pygame.display.flip()
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over