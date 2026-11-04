"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, rendering,
and coordination between game entities like Snake, Food, and Collision.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game state, processes events, updates game entities,
    and handles rendering of the game screen.
    """
    
    def __init__(self, window_width: int = 800, window_height: int = 600) -> None:
        """
        Initialize the Game with specified window dimensions.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
        """
        self.window_width = window_width
        self.window_height = window_height
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.snake = Snake((self.window_width // 2, self.window_height // 2))
        self.food = Food((window_width, window_height))
        self.collision = Collision((window_width, window_height))
        
        # Game state
        self.game_over = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Sets up the game window, handles events, updates game state,
        and renders the game screen.
        
        Returns:
            A string indicating the outcome of the game ('quit' or 'game_over')
        """
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((self.window_width, self.window_height))
        self.clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            if not self.game_over:
                self.update()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        pygame.quit()
        return "game_over" if self.game_over else "quit"
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_pos = self.snake.head
        segments = self.snake.get_segments()
        food_pos = self.food.get_position()
        
        # Check wall collision
        if self.collision.check_wall_collision(head_pos):
            self.game_over = True
            return
        
        # Check self collision
        if self.collision.check_self_collision(head_pos, segments):
            self.game_over = True
            return
        
        # Check food collision
        if self.collision.check_food_collision(head_pos, food_pos):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
    
    def render(self) -> None:
        """
        Render the game screen.
        
        Draws the snake, food, and score on the screen.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], 20, 20)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()