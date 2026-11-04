"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, controls the game loop,
    and coordinates interactions between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            segment_size: Size of each snake segment and grid cell
        """
        # Initialize pygame
        pygame.init()
        
        # Store game parameters
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Create the game screen
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size,
                        screen_width=screen_width,
                        screen_height=screen_height)
        
        # Game state variables
        self.score = 0
        self.running = True
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Clean up pygame
        pygame.quit()
        return "success"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to change snake direction.
        
        Args:
            key: The pressed key code
        """
        # Map keys to directions
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key is pressed
        if key in key_directions:
            self.snake.change_direction(key_directions[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_position = self.snake.get_head_position()
        food_position = self.food.get_position()
        
        # Check if snake ate food
        if Collision.check_food_collision(head_position, food_position, self.segment_size):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 1
            
            # Generate new food
            self.food.generate_food()
        
        # Check boundary collision
        if Collision.check_boundary_collision(head_position, self.screen_width, 
                                            self.screen_height, self.segment_size):
            self.running = False
        
        # Check self collision
        if Collision.check_self_collision(self.snake.get_segments(), self.segment_size):
            self.running = False
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1], 
                                     self.segment_size, self.segment_size))
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                       pygame.Rect(food_pos[0], food_pos[1], 
                                 self.segment_size, self.segment_size))
        
        # Update the display
        pygame.display.flip()