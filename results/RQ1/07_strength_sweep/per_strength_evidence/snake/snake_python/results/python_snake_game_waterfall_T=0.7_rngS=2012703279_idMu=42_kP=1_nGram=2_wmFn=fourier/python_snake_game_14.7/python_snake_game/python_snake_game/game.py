"""
Game orchestration module for the Snake Game.

This module implements the Game class which manages the overall game lifecycle,
including the game loop, event handling, and coordination between game components.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game components.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, fps: int = 10) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
            fps: The frames per second for the game loop
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Initialize pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Initialize game components
        self.snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self.food = Food(screen_width, screen_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit", "game_over")
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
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
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            clock.tick(self.fps)
        
        return "game_over"
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_snake_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
        
        # Check for boundary collision
        if Collision.check_snake_boundary_collision(
            self.snake, self.screen_width, self.screen_height, self.segment_size
        ):
            self.running = False
            return
        
        # Check for self collision
        if Collision.check_snake_self_collision(self.snake):
            self.running = False
            return
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method clears the screen, draws the snake and food, and updates the display.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update display
        pygame.display.flip()