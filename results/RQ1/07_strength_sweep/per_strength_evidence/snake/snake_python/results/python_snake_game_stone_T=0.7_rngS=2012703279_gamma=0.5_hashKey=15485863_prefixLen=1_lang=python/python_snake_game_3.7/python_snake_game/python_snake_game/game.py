"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components including the snake,
    food generation, and collision detection to create a complete
    playable Snake game experience.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each grid segment in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Create game components
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=screen_width // segment_size,
            grid_height=screen_height // segment_size,
            segment_size=segment_size
        )
        self.collision = Collision(
            screen_width=screen_width,
            screen_height=screen_height,
            segment_size=segment_size
        )
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        self.screen = None
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Sets up the game window and manages the game cycle until
        the game ends due to collision or user action.
        
        Returns:
            A string indicating the final game result:
            - "quit" if user closed the window
            - "game_over" if snake died
        """
        # Initialize pygame display
        pygame.display.set_caption("Snake Game")
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        
        # Set up game clock
        self.clock = pygame.time.Clock()
        
        # Mark game as running
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Move the snake
            self.snake.move()
            
            # Check for collisions
            collision_type = self.collision.check_collision(self.snake, self.food)
            
            # Handle collision results
            if collision_type == "food":
                # Grow snake and generate new food
                self.snake.grow()
                self.food.reset()
            elif collision_type == "wall" or collision_type == "self":
                # Game over
                self.running = False
                return "game_over"
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        return "quit"
    
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Clears the screen and redraws the snake, food, and other visual elements.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw food
        food_rect = self.food.get_rect()
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Draw snake
        for segment in self.snake.body:
            segment_rect = self.snake.get_rect(segment)
            pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)
        
        # Update display
        pygame.display.flip()