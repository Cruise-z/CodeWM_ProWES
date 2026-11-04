"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(segment_size=segment_size)
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        
        # Clock for controlling game speed
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to change the snake's direction.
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
        Update game state.
        
        This method handles snake movement, food generation, and collision checking.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        # Boundary collision
        if self.collision.check_snake_boundary_collision(
            self.snake, self.screen_width, self.screen_height
        ):
            self.game_over = True
            return
            
        # Self collision
        if self.collision.check_snake_self_collision(self.snake):
            self.game_over = True
            return
            
        # Food collision
        if self.collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food(
                self.screen_width, 
                self.screen_height, 
                self.snake.segments
            )
    
    def render(self) -> None:
        """
        Render the game state to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        if not self.food.is_eaten():
            pygame.draw.rect(
                self.screen,
                (255, 0, 0),  # Red color
                pygame.Rect(self.food.position[0], self.food.position[1], 
                          self.segment_size, self.segment_size)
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
        
        Controls the game execution flow including input handling, updating,
        rendering, and frame rate control.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Generate initial food
        self.food.generate_food(
            self.screen_width, 
            self.screen_height, 
            self.snake.segments
        )
        
        # Main game loop
        while not self.game_over:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render()
            
            # Control game speed (30 FPS)
            self.clock.tick(30)
        
        # Game over screen
        self.render_game_over()
        
        return "game_over"
    
    def render_game_over(self) -> None:
        """
        Display the game over screen.
        
        Shows the final score and waits for user to close the window.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw game over text
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("GAME OVER", True, (255, 0, 0))
        score_text = font.render(f"Final Score: {self.score}", True, (255, 255, 255))
        
        # Center the text
        game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 50))
        score_rect = score_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 50))
        
        self.screen.blit(game_over_text, game_over_rect)
        self.screen.blit(score_text, score_rect)
        
        # Update display
        pygame.display.flip()
        
        # Wait for user to close window
        waiting = True
        while waiting:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    waiting = False