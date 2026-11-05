"""
Game orchestration module for the Snake Game.

This module implements the main game lifecycle and coordinates
the interaction between the snake, food, and collision detection.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the game lifecycle including initialization,
    updating game state, rendering, and handling user input.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified screen dimensions and segment size.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("GAME_OVER" or "QUIT")
        """
        # Initialize Pygame display
        pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Snake Game")
        
        self.running = True
        self.score = 0
        
        # Generate initial food
        self.food.generate_food(self.snake.get_all_segments())
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "QUIT"
                
                if event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction("RIGHT")
            
            # Update game state
            self._update_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # Adjust speed here (frames per second)
            
        return "GAME_OVER"
    
    def _update_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking,
        and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_position = self.snake.get_head_position()
        snake_segments = self.snake.get_all_segments()
        
        # Check wall collision
        if self.collision.check_wall_collision(head_position):
            self.running = False
            return
            
        # Check self collision
        if self.collision.check_self_collision(snake_segments):
            self.running = False
            return
            
        # Check food collision
        food_position = self.food.get_position()
        if self.collision.check_food_collision(head_position, food_position):
            # Grow the snake and increase score
            self.snake.grow()
            self.score += 10
            
            # Generate new food
            self.food.generate_food(snake_segments)
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update display
        pygame.display.flip()
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.generate_food(self.snake.get_all_segments())
        self.score = 0
        self.running = False