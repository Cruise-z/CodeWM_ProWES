"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities like Snake, Food, and Collision.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Game grid setup
        self.grid_width = grid_width
        self.grid_height = grid_height
        
        # Game state
        self.score = 0
        self.game_over = False
        self.speed = initial_speed
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                            grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to update the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, food consumption, collision detection,
        and score updates.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check if food is eaten
        if self.food.is_eaten(self.snake.head):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for collisions
        if self.collision.check_collision(self.snake.head, self.snake.get_segments()):
            self.game_over = True
    
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, and score on the game window.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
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
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow, handling input, updates, and rendering.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running and not self.game_over:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(self.speed)
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    break
        
        # Clean up
        pygame.quit()
        
        if self.game_over:
            return "game_over"
        else:
            return "quit"