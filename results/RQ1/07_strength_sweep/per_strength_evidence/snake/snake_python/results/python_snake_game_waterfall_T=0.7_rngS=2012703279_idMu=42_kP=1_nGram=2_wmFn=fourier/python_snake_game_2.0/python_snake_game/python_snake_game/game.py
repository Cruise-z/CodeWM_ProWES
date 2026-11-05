"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the game lifecycle,
including handling user input, updating game state, and rendering the game.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, window_width: int = 800, window_height: int = 600, 
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 initial_snake_direction: Tuple[int, int] = (1, 0),
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            window_width: Width of the game window
            window_height: Height of the game window
            initial_snake_position: Starting position of the snake
            initial_snake_direction: Initial direction of the snake
            segment_size: Size of each snake and food segment
        """
        # Game window setup
        self.window_width = window_width
        self.window_height = window_height
        self.screen = pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game elements
        self.snake = Snake(initial_position=initial_snake_position,
                          initial_direction=initial_snake_direction,
                          segment_size=segment_size)
        self.food = Food(grid_width=window_width // segment_size,
                        grid_height=window_height // segment_size,
                        segment_size=segment_size)
        
        # Game state
        self.clock = pygame.time.Clock()
        self.running = False
        self.score = 0
        self.segment_size = segment_size
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Handles snake movement, collision detection, and food collection.
        """
        # Move the snake
        self.snake.move()
        
        # Check if snake ate the food
        if Collision.check_food_collision(
            self.snake.get_all_positions(),
            self.food.get_position(),
            self.segment_size
        ):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
        # Check for collisions
        head_position = self.snake.get_head_position()
        
        # Wall collision
        if Collision.check_wall_collision(
            head_position,
            self.window_width,
            self.window_height,
            self.segment_size
        ):
            self.running = False
            
        # Self collision
        if self.snake.check_collision_with_self():
            self.running = False
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw game elements
        self.snake.draw(self.screen)
        self.food.draw(self.screen)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes the game and continues running until the game ends.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update_game_state()
            self.render()
            self.clock.tick(10)  # Control game speed
            
        # When game ends, show final score
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("Game Over!", True, (255, 255, 255))
        score_text = font.render(f"Final Score: {self.score}", True, (255, 255, 255))
        
        # Display game over message
        self.screen.fill((0, 0, 0))
        self.screen.blit(game_over_text, (self.window_width//2 - 150, self.window_height//2 - 50))
        self.screen.blit(score_text, (self.window_width//2 - 180, self.window_height//2 + 20))
        pygame.display.flip()
        
        # Wait a bit before quitting
        pygame.time.wait(3000)