"""
Game orchestration module for the Snake Game.

This module implements the main game loop and handles the coordination
of game components including the snake, food, and collision detection.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the game lifecycle, including initialization,
    updating game state, rendering, and handling user input.
    """
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 game_speed: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and food item
            initial_snake_position: Starting position of the snake
            game_speed: Speed of the game loop (frames per second)
        """
        # Initialize Pygame display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.game_speed = game_speed
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Initialize game components
        self.snake = Snake(initial_position=initial_snake_position, 
                          segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size,
                        screen_width=screen_width,
                        screen_height=screen_height)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the game.
        
        Returns:
            A string indicating the game result ("GAME_OVER" or "QUIT")
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "QUIT"
                
                if event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs to change snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction("RIGHT")
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(self.game_speed)
            
        return "GAME_OVER"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (Collision.check_snake_boundary_collision(
                self.snake, self.screen_width, self.screen_height, 
                self.segment_size) or
            Collision.check_snake_self_collision(self.snake)):
            self.running = False
            return
            
        # Check if snake ate the food
        if Collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 1
            
            # Generate new food
            self.food.randomize_position()
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Clears the screen, draws the snake and food, and updates the display.
        """
        # Clear the screen
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw the snake
        for segment in self.snake.get_all_segments():
            segment_rect = pygame.Rect(segment[0], segment[1], 
                                      self.segment_size, self.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)  # Green segments
        
        # Draw the food
        self.food.draw(self.screen)
        
        # Update the display
        pygame.display.flip()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self.score
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.randomize_position()
        self.score = 0